package test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Basecls;

public class AccessoriesPageTest extends Basecls {

	@Test
	public void addToCart() throws IOException, InterruptedException {
		hp.clickAccessories();
		int total = ap.showProducts();
		Assert.assertTrue(total > 0, "No products displayed");

		ap.openFirstProduct();
		ap.addToCart();
		screenshot("AddedToCart");
	}
}