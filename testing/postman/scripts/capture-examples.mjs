#!/usr/bin/env node
/**
 * Chạy collection Flow 6 bằng Newman với backend ĐANG CHẠY, rồi ghi response THẬT vào mục
 * "Example" của 19 API (folder 01…09). Các example lỗi (403/404/422…) được giữ nguyên.
 *
 * Cách hoạt động: script dựng một reverse-proxy cục bộ đứng giữa Newman và backend để ghi lại
 * mọi request/response, sau đó ghép đúng request chính của từng item (bỏ qua các request
 * `pm.sendRequest` dùng để verify) theo thứ tự chạy.
 *
 * Cách dùng (từ thư mục testing/postman):
 *   node scripts/capture-examples.mjs aitasker-flow6.postman_collection.json aitasker-flow6.postman_environment.json
 *   node scripts/capture-examples.mjs <collection> <environment> [file-ra]    # mặc định ghi đè <collection>
 *
 * Backend mặc định lấy từ biến baseUrl trong file environment; đổi bằng: TARGET=http://localhost:9090
 * Yêu cầu: Node >= 18; lần đầu cần mạng để `npx` tải newman (hoặc đã `npm i -g newman`).
 */
import { readFileSync, writeFileSync } from 'node:fs';
import http from 'node:http';
import { spawn } from 'node:child_process';

const [colPath, envPath, outPath = colPath] = process.argv.slice(2);
if (!colPath || !envPath) {
  console.error('Usage: node capture-examples.mjs <collection.json> <environment.json> [output.json]');
  process.exit(2);
}

const collection = JSON.parse(readFileSync(colPath, 'utf8'));
const environment = JSON.parse(readFileSync(envPath, 'utf8'));
const envBase = (environment.values.find((v) => v.key === 'baseUrl') || {}).value;
const target = new URL(process.env.TARGET || envBase || 'http://localhost:8080');

// ───────────── 1. Reverse-proxy ghi lại traffic ─────────────
const captured = []; // { method, path, code, status, headers, body }
const canon = (k) => k.replace(/(^|-)([a-z])/g, (_, a, b) => a + b.toUpperCase());

const proxy = http.createServer((req, res) => {
  const chunks = [];
  req.on('data', (c) => chunks.push(c));
  req.on('end', () => {
    const headers = { ...req.headers, host: target.host };
    delete headers['accept-encoding']; // nhận body dạng thường để dễ ghi
    const up = http.request(
      { hostname: target.hostname, port: target.port || 80, path: req.url, method: req.method, headers },
      (upRes) => {
        const out = [];
        upRes.on('data', (c) => out.push(c));
        upRes.on('end', () => {
          const body = Buffer.concat(out);
          captured.push({
            method: req.method,
            path: new URL(req.url, 'http://x').pathname,
            code: upRes.statusCode,
            status: upRes.statusMessage,
            headers: Object.entries(upRes.headers)
              .filter(([k]) => k !== 'set-cookie')
              .map(([k, v]) => ({ key: canon(k), value: String(v) })),
            body: body.toString('utf8'),
          });
          const h = { ...upRes.headers };
          delete h['transfer-encoding'];
          h['content-length'] = body.length;
          res.writeHead(upRes.statusCode, h);
          res.end(body);
        });
      },
    );
    up.on('error', (e) => { res.writeHead(502); res.end('proxy error: ' + e.message); });
    up.end(Buffer.concat(chunks));
  });
});

await new Promise((r) => proxy.listen(0, '127.0.0.1', r));
const proxyUrl = `http://127.0.0.1:${proxy.address().port}`;
console.log(`Proxy ${proxyUrl}  →  ${target.origin}`);

// ───────────── 2. Chạy Newman qua proxy ─────────────
const extra = (process.env.NEWMAN_ARGS || '').split(' ').filter(Boolean);
const code = await new Promise((resolve) => {
  const p = spawn('npx', ['--yes', 'newman', 'run', colPath, '-e', envPath, '--env-var', `baseUrl=${proxyUrl}`, ...extra], {
    stdio: 'inherit', shell: process.platform === 'win32',
  });
  p.on('close', (c) => resolve(c));
  p.on('error', () => resolve(-1));
});
proxy.close();
if (code === -1 || captured.length === 0) {
  console.error('\nNewman không chạy được hoặc không có request nào tới backend. Kiểm tra backend đã chạy chưa.');
  process.exit(1);
}

// ───────────── 3. Ghép request chính của từng item (theo thứ tự chạy) ─────────────
const pathRegex = (url) => new RegExp('^/' + (url.path || []).map((s) => s.replace(/\{\{[^}]+\}\}/g, '[^/]+')).join('/') + '$');
const prettify = (t) => { try { return JSON.stringify(JSON.parse(t), null, 2); } catch { return t; } };
const MOCK_TAG = 'mẫu suy từ source code';
const stamp = new Date().toISOString().slice(0, 10);

let cursor = 0, ok = 0, total = 0;
const missing = [];
for (const folder of collection.item) {
  const isCore = /^0[1-9] /.test(folder.name);
  for (const it of folder.item) {
    // Mọi item (kể cả Setup/Negative) đều phải đẩy con trỏ để khớp đúng thứ tự chạy.
    const re = pathRegex(it.request.url);
    let idx = -1;
    for (let i = cursor; i < captured.length; i += 1) {
      if (captured[i].method === it.request.method && re.test(captured[i].path)) { idx = i; break; }
    }
    if (idx >= 0) cursor = idx + 1;
    if (!isCore) continue;
    total += 1;
    const hit = idx >= 0 ? captured[idx] : null;
    if (!hit || hit.code < 200 || hit.code >= 300) { missing.push(`${it.name} (${hit ? hit.code : 'không có response'})`); continue; }
    const orig = JSON.parse(JSON.stringify(it.request));
    delete orig.description;
    const real = {
      name: `${hit.code} ${hit.status} – response thật (${stamp})`,
      originalRequest: orig, status: hit.status, code: hit.code, _postman_previewlanguage: 'json',
      header: hit.headers, cookie: [], body: prettify(hit.body),
    };
    it.response = (it.response || []).filter((e) => !(String(e.name).includes(MOCK_TAG) && e.code >= 200 && e.code < 300));
    it.response.unshift(real);
    ok += 1;
  }
}

writeFileSync(outPath, JSON.stringify(collection, null, 2) + '\n', 'utf8');
console.log(`\nĐã ghi ${ok}/${total} example thật vào ${outPath}`);
if (missing.length) {
  console.log('Chưa lấy được response 2xx cho:\n - ' + missing.join('\n - '));
  process.exit(3);
}
