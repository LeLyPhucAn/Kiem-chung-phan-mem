const { setHeadlessWhen } = require('@codeceptjs/configure');

setHeadlessWhen(process.env.HEADLESS !== 'false');

/** @type {CodeceptJS.MainConfig} */
exports.config = {
  tests: './tests/*_test.js',
  output: './output',
  helpers: {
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
