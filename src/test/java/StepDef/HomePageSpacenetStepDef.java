package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageSpacenetStepDef {
	@Given("the user accesses the home page")
	public void the_user_accesses_the_home_page() {
		Config.driver = new ChromeDriver ();
		String url = "https://spacenet.tn/" ;
		Config.maximize();
		Config.driver.get(url);
		Config.attente();
	
	}
	@When("the user hovers the mouse over {string}")
	public void the_user_hovers_the_mouse_over(String menuC) {
		HomePage page = new HomePage ();
		page.hoverOnCategories(menuC);
		
		
	  
	}
	@When("the user hovers the mouse over {string} also the user clicks on the submenu {string}")
	public void the_user_hovers_the_mouse_over_also_the_user_clicks_on_the_submenu(String menutitle, String submenutitle) {
		HomePage page = new HomePage ();
		page.ClickOnMenu(menutitle, submenutitle);
	}
	   
	 
	@Then("the user is redirected to the submenu page {string}")
	public void the_user_is_redirected_to_the_submenu_page(String submenutitle) {
		HomePage page = new HomePage ();
		page.verif(submenutitle);
	  
	}
}
