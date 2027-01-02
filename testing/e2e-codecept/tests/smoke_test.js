// Kiem tra nhanh 2 trang cong khai cua AITasker (/, /login)
Feature('Smoke Test - Public Pages');

// Mo trang chu va xac nhan URL dung /
Scenario('Trang chu (/) hien thi khong loi', ({ I }) => {
  I.amOnPage('/');
  I.waitForElement('body', 5);
  I.seeInCurrentUrl('/');
});

// Mo trang dang nhap va xac nhan co form, input, nut bam
Scenario('Trang dang nhap (/login) hien thi form co ban', ({ I }) => {
  I.amOnPage('/login');
  I.waitForElement('form', 5);
  I.seeElement('input');
  I.seeElement('button');
});
