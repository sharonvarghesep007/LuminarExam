package page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

public class HomePage {

	WebDriver driver;
	By links = By.tagName("a");
	By logo = By.xpath("//img[contains(@src,'logo') or contains(@alt,'logo') or contains(@alt,'Khadi India')]");
	By register = By.xpath("//a[contains(@href,'users/registration')]");
	By accessories = By.xpath("//a[contains(@href,'category=Accessories')]");
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	public int countLinks() {
		List<WebElement> all = driver.findElements(links);
		System.out.println("Total links = " + all.size());
		return all.size();
	}

	public boolean logoDisplayed() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement l = wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
		return l.isDisplayed();
	}

	public void clickRegister() {
		WebElement r = driver.findElement(register);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", r);
	}

	public void clickAccessories() {
		List<WebElement> all = driver.findElements(accessories);
		for (WebElement w : all) {
			if (w.isDisplayed()) {
				w.click();
				break;
			}
		}
	}
}