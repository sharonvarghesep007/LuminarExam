package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

	WebDriver driver;
	By name = By.id("name");
	By email = By.id("email");
	By mobile = By.id("mobile");
	By pass = By.id("password");
	By cpass = By.id("password_confirmation");
	By terms = By.id("terms");
	By home = By.xpath("//a[contains(.,'Back to Home')]");

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
	}

	public void fillInfo() {
		driver.findElement(name).sendKeys("zia sharon");
		driver.findElement(email).sendKeys("zia" + System.currentTimeMillis() + "@gmail.com");
		driver.findElement(mobile).sendKeys("9876543210");
		driver.findElement(pass).sendKeys("Zia@1234");
		driver.findElement(cpass).sendKeys("Zia@1234");
		driver.findElement(terms).click();
	}

	public boolean checkTerms() {
		return driver.findElement(terms).isSelected();
	}

	public void backHome() {
		driver.findElement(home).click();
	}
}