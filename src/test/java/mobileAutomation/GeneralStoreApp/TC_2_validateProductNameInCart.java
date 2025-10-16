package mobileAutomation.GeneralStoreApp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import utils.commonUtils;

public class TC_2_validateProductNameInCart extends commonUtils {

	
	@Test(priority=0 , enabled =true)
	public void scrollAllProducts() {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(60));
		driver.findElement(By.id("android:id/text1")).click();
		scrollToElement("Argentina");
		driver.findElement(By.xpath("//android.widget.TextView[@text='Argentina']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Mounika");
        driver.hideKeyboard();
        driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
        scrollToElement("Jordan 6 Rings");
        
       int products = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
       
       for(int i=0;i<products;i++)
       {
    	 String productName=  driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
    	 if(productName.equalsIgnoreCase("Jordan 6 Rings"))
    	 {
    		 driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
    	 }
       }
    driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
    wait.until(ExpectedConditions.textToBePresentInElementLocated(
    	    By.id("com.androidsample.generalstore:id/toolbar_title"), "Cart"));
    
    List<WebElement> cartProducts= driver.findElements(By.id("com.androidsample.generalstore:id/productName"));
  for(WebElement eachProductInCart :cartProducts)
  {
	if(eachProductInCart.getText().equalsIgnoreCase("Jordan 6 Rings"));
	{
		System.out.println("true");
		break;
	}
 }
 		
	}
	
	
	
}
