// Cau hinh CodeceptJS dung Playwright de chay test E2E frontend
const { setHeadlessWhen } = require('@codeceptjs/configure');

setHeadlessWhen(process.env.HEADLESS !== 'false');

/** @type {CodeceptJS.MainConfig} */
exports.config = {
  // Duong dan file kich ban test va thu muc xuat ket qua
  tests: './tests/*_test.js',
  output: './output',
  helpers: {
    // Cau hinh trinh duyet Chromium va base URL frontend
    Playwright: {
      browser: 'chromium',
      url: process.env.E2E_BASE_URL || 'http://localhost:5173',
      show: process.env.HEADLESS === 'false',
      waitForTimeout: 5000,
    },
  },
  include: {},
  name: 'aitasker-e2e-codecept',
};
