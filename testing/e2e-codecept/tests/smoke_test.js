Feature('Smoke Test - Public Pages');

Scenario('Trang chu (/) hien thi khong loi', ({ I }) => {
  I.amOnPage('/');
  I.waitForElement('body', 5);
  I.seeInCurrentUrl('/');
});

Scenario('Trang dang nhap (/login) hien thi form co ban', ({ I }) => {
  I.amOnPage('/login');
  I.waitForElement('form', 5);
  I.seeElement('input');
  I.seeElement('button');
});
