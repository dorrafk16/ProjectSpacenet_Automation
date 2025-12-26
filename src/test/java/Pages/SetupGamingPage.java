package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class SetupGamingPage {

	  @FindBy(xpath="/html/body/main/section/div[4]/div/div[2]/section/section/div[3]/div/div/div[1]/div/div/div/div[2]/h2/a")
	   List <WebElement> menus;
	  @FindBy(xpath="/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/h1")
	   WebElement verif;

   public SetupGamingPage () {
	   PageFactory.initElements(Config.driver, this);
	   
   }
   
   public void clickOnProduct (String menutitle) {   
   
   try {
	   for (WebElement menu:menus) {
		   System.out.println(menu.getText());
			 if (menu.getText().contains(menutitle)) {
				 menu.click();
   }
	   }
      
   }catch (Exception e) {
	// TODO: handle exception
   }
}
   public void verifProd (String menutitle) {
	 Assert.assertEquals(verif.getText().toLowerCase(), menutitle.toLowerCase());
   }
   }
