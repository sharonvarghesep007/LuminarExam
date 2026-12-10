package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Basecls;

public class HomePageTest extends Basecls {

	@Test(priority = 1)
	public void linkCount() {
		int count = hp.countLinks();
		Assert.assertTrue(count > 0, "No links found");
	}

	@Test(priority = 2)
	public void logoVerify() {
		Assert.assertTrue(hp.logoDisplayed(), "Logo is not displayed");
	}
}