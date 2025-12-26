package Pages;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Helper.Config;

public class ExampleProductPage {
	@FindBy(xpath="/html/body/main/section/div[4]/div/div[2]/section/section/div[3]/div/div/div[1]/div/div/div/div[2]/h2/a")
	   List <WebElement> menus;
	@FindBy(xpath="/html/body/main/section/div[4]/div/div[2]/section/section/div[3]/div/div/div[1]/div/div[7]/div/div[2]/div[3]/div/div[1]/label")
	   WebElement verifStock;
	@FindBy(xpath="/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/h1")
	   WebElement verif;
	@FindBy(xpath="/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/div[4]/div/form/div[2]/div[1]/div[2]/button/span")
	   WebElement addtocart ;
	@FindBy(xpath = "/html/body/div[10]/div/div/div[2]/div/div[2]/div/div/a")
	   WebElement passerALaCaisse ;
	@FindBy(xpath = "/html/body/main/section/div[2]/div/section/div/div[1]/div[1]/div[2]/ul/li/div/div[2]/div[1]/a")
	   WebElement verifCart ;
	
	   public ExampleProductPage() {
	        PageFactory.initElements(Config.driver, this);
	   }

	    // Click on a product by menu title
	    public void clickOnProduct(String menuTitle) {
	        try {
	            for (WebElement menu : menus) {
	                System.out.println(menu.getText());

	                if (menu.getText().contains(menuTitle)) {
	                    Assert.assertEquals("En stock", verifStock.getText());
	                    menu.click();
	                  
	                }
	            }
	        }catch (Exception e) {
	        }    
	    }
	    
	    
	    public void clickAcheter() {
	        WebDriverWait wait = new WebDriverWait(Config.driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.elementToBeClickable(addtocart));
	        addtocart.click();
	    }

	    public void goToCheckout() {
	        WebDriverWait wait = new WebDriverWait(Config.driver, Duration.ofSeconds(15));
	        wait.until(ExpectedConditions.elementToBeClickable(passerALaCaisse));
	        passerALaCaisse.click();
	    }

	    public void verifyProductInCart(String productTitle) {
	        Assert.assertEquals(productTitle.toLowerCase(), verifCart.getText().toLowerCase());
	    }
	   		   	
	    }
	   
