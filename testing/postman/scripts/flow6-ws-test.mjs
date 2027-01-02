// Test WebSocket/STOMP cho Flow 6. Chạy ở thư mục gốc repo, SAU khi đã chạy Newman:
//   node testing/postman/scripts/flow6-ws-test.mjs
import fs from 'node:fs';

const envPath = process.argv[2] ?? 'testing/postman/aitasker.postman_environment.json';
const env = Object.fromEntries(JSON.parse(fs.readFileSync(envPath, 'utf8')).values.map(v => [v.key, v.value]));
const base = env.baseUrl || 'http://localhost:8080';
const wsUrl = base.replace(/^http/, 'ws') + '/ws/websocket';
const sleep = ms => new Promise(r => setTimeout(r, ms));

async function api(method, path, token, body) {
  const res = await fetch(base + path, {
    method,
    headers: { 'Content-Type': 'application/json', ...(token && { Authorization: 'Bearer ' + token }) },
    body: body && JSON.stringify(body),
  });
  if (!res.ok) throw new Error(`${method} ${path.split('?')[0]} trả ${res.status}`);
  return res.json();
}
const login = async who => (await api('POST', '/api/auth/login', null,
  { email: env[who + 'Email'], password: env[who + 'Password'] })).token;

function stomp(token) {
  const ws = new WebSocket(wsUrl);
  const c = { frames: [], closed: false, connected: false };
  c.send = (cmd, headers, body = '') =>
    ws.send(cmd + '\n' + Object.entries(headers).map(([k, v]) => `${k}:${v}\n`).join('') + '\n' + body + '\0');
  c.close = () => ws.close();
  c.rejected = () => c.closed || c.frames.some(f => f.startsWith('ERROR'));
  return new Promise(resolve => {
    const done = () => resolve(c);
    ws.onopen = () => c.send('CONNECT', { 'accept-version': '1.2', host: 'localhost', Authorization: 'Bearer ' + token });
    ws.onmessage = e => {
      for (const f of String(e.data).split('\0').map(s => s.replace(/^[\r\n]+/, '')).filter(Boolean)) {
        c.frames.push(f);
        if (f.startsWith('CONNECTED')) { c.connected = true; done(); }
        if (f.startsWith('ERROR')) done();
      }
    };
    ws.onclose = () => { c.closed = true; done(); };
    ws.onerror = () => { c.closed = true; done(); };
    setTimeout(done, 5000);
  });
}

let failed = 0;
const report = (id, name, ok, note = '') => {
  if (!ok) failed++;
  console.log(`${ok ? 'PASS' : 'FAIL'}  ${id}  ${name}${note && '  (' + note + ')'}`);
};

const admin = await login('admin');
const client = await login('client');
const expert = await login('expert');
const victim = await login('victim'); // CLIENT không thuộc project
const projects = (await api('GET', '/api/projects/client', client)).data;
if (!projects.length) throw new Error('Chưa có project: hãy chạy Newman trước');
const project = projects.reduce((a, b) => (b.id > a.id ? b : a));
const users = (await api('GET', `/api/admin/users?keyword=${encodeURIComponent(env.victimEmail)}&page=0&size=10`, admin)).data.content;
const victimId = users.find(u => u.email.toLowerCase() === env.victimEmail.toLowerCase()).id;
const topic = `/topic/projects/${project.id}`;
const history = () => api('GET', `/api/messages/project/${project.id}`, client);

const listener = await stomp(expert);
if (!listener.connected) throw new Error('Thành viên Project không CONNECT được, kiểm tra URL ' + wsUrl);
listener.send('SUBSCRIBE', { id: 'sub-0', destination: topic });
await sleep(1000);
report('F6-WS-00', 'Thành viên Project SUBSCRIBE được', !listener.rejected());

async function sendAs(token, receiverId, content) {
  const c = await stomp(token);
  if (c.connected) {
    c.send('SEND', { destination: '/app/chat.send', 'content-type': 'application/json' },
      JSON.stringify({ projectId: project.id, receiverId, content }));
    await sleep(1500);
  }
  c.close();
  return c.connected;
}
const heard = text => listener.frames.some(f => f.startsWith('MESSAGE') && f.includes(text));
const count = () => listener.frames.filter(f => f.startsWith('MESSAGE')).length;

// Đối chứng: tin hợp lệ phải được lưu, nếu không thì các case "không lưu" vô nghĩa
const ok = 'flow6-valid-' + Date.now();
await sendAs(client, project.expertId, ok);
const saved = (await history()).some(m => m.content === ok);
report('F6-WS-01', 'Tin hợp lệ được lưu', saved);
const canHear = heard(ok);
const broadcastNote = canHear ? 'đã kiểm tra lưu + broadcast' : 'chỉ kiểm tra lưu; không nghe được broadcast ở ' + topic;

async function notDelivered(id, name, token, receiverId, content) {
  const before = (await history()).length;
  const heardBefore = count();
  const connected = await sendAs(token, receiverId, content);
  const after = (await history()).length;
  report(id, name, saved && connected && after === before && count() === heardBefore,
    connected ? broadcastNote : 'không CONNECT được');
}
await notDelivered('F6-DATA-02', 'content rỗng không được lưu', client, project.expertId, '');
await notDelivered('F6-DATA-13', 'Người ngoài Project gửi tin bị chặn', victim, project.expertId, 'outsider-' + Date.now());
await notDelivered('F6-DATA-14', 'receiverId ngoài Project bị chặn', client, victimId, 'wrong-receiver-' + Date.now());

async function subscribeRejected(id, name, destination) {
  const c = await stomp(victim);
  const connected = c.connected;
  if (connected) { c.send('SUBSCRIBE', { id: 'sub-0', destination }); await sleep(1500); }
  report(id, name, connected && c.rejected(), connected ? '' : 'không CONNECT được');
  c.close();
}
await subscribeRejected('F6-DATA-15', 'Người ngoài Project SUBSCRIBE bị từ chối', topic);
await subscribeRejected('F6-DATA-16', 'SUBSCRIBE wildcard bị từ chối', '/topic/**');

const banned = await stomp(victim);
try {
  await api('PUT', `/api/admin/users/${victimId}/ban`, admin);
  if (banned.connected) { banned.send('SUBSCRIBE', { id: 'sub-0', destination: '/user/queue/flow6' }); await sleep(1500); }
  report('F6-WS-02', 'User bị ban không SUBSCRIBE được', banned.connected && banned.rejected());
  const again = await stomp(victim);
  report('F6-WS-03', 'User bị ban không CONNECT được', !again.connected);
  again.close();
} finally {
  banned.close();
  await api('PUT', `/api/admin/users/${victimId}/unban`, admin);
}
listener.close();
console.log(failed ? `\n${failed} case FAIL` : '\nTất cả PASS');
process.exit(failed ? 1 : 0);
