package page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccessoriesPage {

	WebDriver driver;
	By products = By.xpath("//div[contains(@class,'product-box-2')]");
	By names = By.xpath("//h2[contains(@class,'product-title')]/a");
	By firstproduct = By.xpath("(//h2[contains(@class,'product-title')]/a)[1]");
	By addtocart = By.xpath("//button[contains(@class,'add-to-cart')]");

	public AccessoriesPage(WebDriver driver) {
		this.driver = driver;
	}

	public int showProducts() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(products));

		List<WebElement> list = driver.findElements(names);
		for (WebElement w : list) {
			System.out.println(w.getAttribute("textContent"));
		}
		return list.size();
	}

	public void openFirstProduct() {
		driver.findElement(firstproduct).click();
	}

	public void addToCart() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.presenceOfElementLocated(addtocart));

		driver.findElement(addtocart).click();
		Thread.sleep(2000);
	}
}