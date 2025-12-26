package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.SetupGamingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SetupGamingPageStepDef {

@Given("the user accesses the Setup Gaming page")
public void the_user_accesses_the_setup_gaming_page() {
   Config.driver = new ChromeDriver ();
   Config.maximize();
   String url = "https://spacenet.tn/1390-setup-gaming";
   Config.driver.get(url);
   
}
@When("they click on the product {string}")
public void they_click_on_the_product(String menutitle) {
	SetupGamingPage s = new SetupGamingPage ();
	s.clickOnProduct(menutitle);
  
}
@Then("the user is redirected to the product page {string}")
public void the_user_is_redirected_to_the_product_page(String menutitle) {
	SetupGamingPage s = new SetupGamingPage ();
	s.verifProd(menutitle);
}

}
