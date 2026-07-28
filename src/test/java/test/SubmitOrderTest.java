package test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automation.pageobjects.CartPage;
import automation.pageobjects.CheckOutPage;
import automation.pageobjects.ConfirmationPage;
import automation.pageobjects.LandingPage;
import automation.pageobjects.OrderPage;
import automation.pageobjects.ProductCatalouge;
import test.testcomponents.BaseTest;

public class SubmitOrderTest extends BaseTest {

	String productname = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void submitOrder(HashMap<String, String> input) throws IOException {

		LandingPage lpage = launchApplication();
		ProductCatalouge pcat = lpage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = pcat.getProductList();
		pcat.addProductToCart(input.get("product"));
		CartPage cartPage = pcat.goToCartPage();

		Boolean match = cartPage.verifyProductDisplay(productname);
		Assert.assertTrue(match);
		CheckOutPage checkoutPage = cartPage.goToCheckOut();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();

		String confirmMsg = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void orderHistoryTest() {
		ProductCatalouge pcat = lpage.loginApplication("medigadda@gmail.com", "Medigadda12");
		OrderPage orderPage = pcat.goToOrdersPage();
		orderPage.verifyOrderDisplay(productname);
	}

	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDatatoMap(
				System.getProperty("user.dir") + "/src/test/java/test/data/PurchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}

//	@DataProvider
//	public Object[][] getData() throws IOException {
//
////		return new Object[][] { { "medigadda@gmail.com", "Medigadda12", "ZARA COAT 3" },
////			{ "medigadda@gmail.com", "Medigadda12", "ZARA COAT 3" } };
//
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "medigadda@gmail.com");
//		map.put("password", "Medigadda12");
//		map.put("product", "ZARA COAT 3");
//
//		HashMap<String, String> map2 = new HashMap<String, String>();
//		map2.put("email", "medigadda@gmail.com");
//		map2.put("password", "Medigadda12");
//		map2.put("product", "ZARA COAT 3");
//
//		return new Object[][] { { map }, { map2 } };
//

	// }

}
