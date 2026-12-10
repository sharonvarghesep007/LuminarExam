package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Basecls;

public class RegisterPageTest extends Basecls {

	@Test
	public void register() {
		hp.clickRegister();
		Assert.assertTrue(driver.getCurrentUrl().contains("registration"), "Register page not opened");

		rp.fillInfo();
		Assert.assertTrue(rp.checkTerms(), "Terms not selected");

		rp.backHome();
		Assert.assertFalse(driver.getCurrentUrl().contains("registration"), "Back to home not working");
	}
}