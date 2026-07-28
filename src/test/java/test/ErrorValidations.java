package test;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import automation.pageobjects.CartPage;
import automation.pageobjects.ProductCatalouge;
import test.testcomponents.BaseTest;
import test.testcomponents.Retry;

public class ErrorValidations extends BaseTest {

	@Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
	public void LoginErrorValidation() throws IOException {

	    lpage = launchApplication();
	    lpage.loginApplication("medigadda@gmaiel.com", "Medigadda12");
		Assert.assertEquals("Incorrect email or password.", lpage.getErrorMessage());
	}
	
	@Test
	public void ProductErrorValidation() throws IOException {
		String productname = "ZARA COAT 3";

		ProductCatalouge pcat = lpage.loginApplication("medigadda@gmail.com", "Medigadda12");
		List<WebElement> products = pcat.getProductList();
		pcat.addProductToCart(productname);
		CartPage cartPage = pcat.goToCartPage();

		Boolean match = cartPage.verifyProductDisplay(productname);
		Assert.assertTrue(match);
	}
}
