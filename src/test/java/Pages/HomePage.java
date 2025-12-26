package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePage {
     @FindBy(xpath="/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/div/span")
     WebElement menu1 ;
     @FindBy(xpath="/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/nav/div[2]/ul/li/a/span")
     List <WebElement> menus;
     @FindBy(xpath="/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/nav/div[2]/ul/li[2]/div/ul/li[1]/div/ul/li/a/span")
     List <WebElement> submenus;
     @FindBy(xpath= "/html/body/main/section/div[4]/div/div[2]/section/h1")
     WebElement verifpage;
 public HomePage () {
	 PageFactory.initElements(Config.driver, this);
	 
 }
 public void hoverOnCategories(String menuC) {
	    WebElement menuCa = menu1 ; { 
	    	menuCa.getText().contains(menuC) ;
	    Actions actions = new Actions(Config.driver);
	    actions.moveToElement(menu1).perform();
	    }
 }
 public void ClickOnMenu (String menutitle,String submenutitle) {
	
	 try {
	        
		 for (WebElement menu:menus) {
			 if (menu.getText().contains(menutitle)) {
				 Actions action = new Actions (Config.driver);
				 action.moveToElement(menu).perform();
		 for (WebElement submenu:submenus) {
			 if (submenu.getText().contains(submenutitle)) {
				 submenu.click();
			 }
		 }
				 
			 }
		 }
	 } catch (Exception e) {
		// TODO: handle exception
	}
 }
 public void verif (String submenutitle) {
	 Assert.assertEquals(submenutitle,verifpage.getText());
 }

	
 }
