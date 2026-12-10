import { test, expect } from '@playwright/test';
import { RegisterPage } from '../pages/RegistrationPage';
import testData from '../testdata/keralaPropertyData.json';

test.describe('Kerala Property - Registration', () => {
  let registerPage: RegisterPage;
    test.beforeEach(async ({ page }) => {
        registerPage = new RegisterPage(page);
        await registerPage.navigate(testData.url);
    });

    test('Verify page title', async ({ page }) => {
        await expect(page).toHaveTitle(testData.expectedTitle);
    });

    test('Register as Builder', async ({ page }) => {
    await registerPage.selectUserType(testData.userType);
    await expect(registerPage.userTypeDropdown).toHaveValue('builder');
    const { name, emailPrefix, emailDomain, phone, password } = testData.registration;
    await registerPage.fillRegistrationForm({name,email: `${emailPrefix}${Date.now()}@${emailDomain}`,phone,password,});
    await registerPage.submitForm();
    await expect(page).toHaveURL(new RegExp(testData.loginUrlPattern), { timeout: 60000 });
    await expect(registerPage.successMessage).toContainText(testData.successMessage);
    await registerPage.takeFullPageScreenshot(testData.screenshotPath);
  });
});