package stepdefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import automation.pageobjects.CartPage;
import automation.pageobjects.CheckOutPage;
import automation.pageobjects.ConfirmationPage;
import automation.pageobjects.LandingPage;
import automation.pageobjects.ProductCatalouge;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import test.testcomponents.BaseTest;

public class StepDefinitions extends BaseTest {

	public LandingPage landingPage;
	ProductCatalouge pcat;
	ConfirmationPage cfPage;

	@Given(" i landed on ecommerce page")
	public void iLandedOnPage() throws IOException {
		landingPage = launchApplication();
	}

	@Given("^ logged in with (.+) and password(.+) $ ")
	public void loggedInwithCredentials(String email, String password) {
		pcat = landingPage.loginApplication(email, password);
	}

	@When("^ i adde the product (.+) to cart $")
	public void prodtoCart(String productName) {
		List<WebElement> products = pcat.getProductList();
		pcat.addProductToCart(productName);
	}

	@When("^ checkout (.+) and submit the order $")
	public void checkoutSubmit(String productName) {
		CartPage cartPage = pcat.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(productName);
		CheckOutPage cpage = cartPage.goToCheckOut();
		cpage.selectCountry("india");
		cfPage = cpage.submitOrder();
	}
	@Then("{string} message is displayed")
	public void checkMessage(String msg) {
		String cgMessage = cfPage.getConfirmationMessage();
		Assert.assertTrue(cgMessage.equalsIgnoreCase(msg));
	}
}
