package mobileAutomation.GeneralStoreApp;

import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import utils.commonUtils;

public class TC_3_validatingCartSum extends commonUtils {

	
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
        scrollToElement("Air Jordan 4 Retro");
        driver.findElement(By.id("com.androidsample.generalstore:id/productAddCart")).click();
        scrollToElement("Jordan 6 Rings");
        driver.findElement(By.id("com.androidsample.generalstore:id/productAddCart")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
        	    By.id("com.androidsample.generalstore:id/toolbar_title"), "Cart"));
        
        List<WebElement> sumValues= driver.findElements(By.id("com.androidsample.generalstore:id/productPrice"));
        System.out.println(sumValues.size());
        double totalSum=0;
        scrollToEnd();
        for(WebElement eachSum:sumValues)
        {
        	totalSum+=Double.parseDouble((eachSum.getAttribute("text")).replace("$","").trim());
        }
        
        double finalCartValue = Double.parseDouble((driver.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getAttribute("text")).replace("$","").trim());
        Assert.assertEquals(finalCartValue, totalSum);
        
	}
	
	
	
}
