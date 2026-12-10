import { Page, Locator } from '@playwright/test';

export class RegisterPage {
  readonly page: Page;
  readonly userTypeDropdown: Locator;
  readonly nameInput: Locator;
  readonly emailInput: Locator;
  readonly passwordInput: Locator;
  readonly confirmPasswordInput: Locator;
  readonly phoneInput: Locator;
  readonly createAccountButton: Locator;
  readonly successMessage: Locator;

  constructor(page: Page) {
    this.page = page;
    this.userTypeDropdown = page.getByLabel('I am a', { exact: true });
    this.nameInput = page.getByLabel('Name', { exact: true });
    this.emailInput = page.getByLabel('Email Address', { exact: true });
    this.passwordInput = page.getByLabel('Password', { exact: true });
    this.confirmPasswordInput = page.getByLabel('Confirm Password', { exact: true });
    this.phoneInput = page.getByLabel('Phone / Mobile', { exact: true });
    this.createAccountButton = page.getByRole('button', { name: 'Create Account' });
    this.successMessage = page.getByRole('heading', { name: /Account created/ });
  }

  async navigate(url: string) {
    await this.page.goto(url);
    await this.page.evaluate(() => {
      document.querySelectorAll('.form-group > label').forEach((label) => {
        const control = label.parentElement?.querySelector(
          'input:not([type="hidden"]), select'
        );
        if (control?.id) label.setAttribute('for', control.id);
      });
    });
  }

  async selectUserType(type: string) {
    await this.userTypeDropdown.selectOption({ label: type });
  }

  async fillRegistrationForm(data: {
    name: string;
    email: string;
    phone: string;
    password: string;
  }) {
    await this.nameInput.fill(data.name);
    await this.emailInput.fill(data.email);
    await this.passwordInput.fill(data.password);
    await this.confirmPasswordInput.fill(data.password);
    await this.phoneInput.fill(data.phone);
  }

  async submitForm() {
    await this.createAccountButton.click();
  }

  async takeFullPageScreenshot(path: string) {
    await this.page.screenshot({ path, fullPage: true });
  }
}