package base;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.AccessoriesPage;
import page.HomePage;
import page.RegisterPage;

public class Basecls {

	public static WebDriver driver;
	public static HomePage hp;
	public static RegisterPage rp;
	public static AccessoriesPage ap;

	public static ExtentSparkReporter reporter;
	public static ExtentReports extend;
	public static ExtentTest test;

	@BeforeTest
	public void reportSetup() {
		reporter = new ExtentSparkReporter("./Report/myreport1.html");
		reporter.config().setDocumentTitle("Automationreport");
		reporter.config().setReportName("Functional testing");
		reporter.config().setTheme(Theme.DARK);
		extend = new ExtentReports();
		extend.attachReporter(reporter);
		extend.setSystemInfo("Browser name", "chrome");
	}

	@BeforeMethod
	public void setUp(Method mthd) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.ekhadiindia.com");

		hp = new HomePage(driver);
		rp = new RegisterPage(driver);
		ap = new AccessoriesPage(driver);
		test = extend.createTest(mthd.getName());
	}

	@AfterMethod
	public void tearDown(ITestResult result) throws IOException {
		if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, "test case failed is " + result.getName());
			test.log(Status.FAIL, "test case failed is " + result.getThrowable());
		} else if (result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, "test case skipped is " + result.getName());
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "test case passes is " + result.getName());
		}
		driver.quit();
	}

	@AfterTest
	public void end() {
		extend.flush();
	}

	public void screenshot(String name) throws IOException {
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("./Screenshots/" + name + ".png"));
	}
}