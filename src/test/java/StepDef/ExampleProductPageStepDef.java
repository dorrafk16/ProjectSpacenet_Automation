package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.ExampleProductPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ExampleProductPageStepDef {


	@Given("the product page for {string} is displayed and the product is in stock")
	public void the_product_page_for_is_displayed_and_the_product_is_in_stock(String productTitle) {
		   Config.driver = new ChromeDriver ();
		   Config.maximize();
		   String url = "https://spacenet.tn/1390-setup-gaming";
		   Config.driver.get(url);
		   ExampleProductPage s = new ExampleProductPage () ;
		   s.clickOnProduct(productTitle);
		   }	   
		
	   @When("the user clicks on \"j'achète\"")
	       public void the_user_clicks_on_jachete() {
		   ExampleProductPage s = new ExampleProductPage () ;
	       s.clickAcheter();
	       s.goToCheckout();	
	
	}
	@Then("the user is redirected to the cart page")
	public void the_user_is_redirected_to_the_cart_page(String cart) {
		ExampleProductPage s = new ExampleProductPage () ;
		s.verifyProductInCart(cart);
	}
	 @Then("the product {string} is listed in the cart")
	    public void the_product_is_listed_in_the_cart(String productTitle) {
		 ExampleProductPage s = new ExampleProductPage () ;
	        s.verifyProductInCart(productTitle);


	}
}
