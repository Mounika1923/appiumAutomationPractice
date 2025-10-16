package mobileAutomation.GeneralStoreApp;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import utils.commonUtils;

public class TC_4_validatingTermsAndConditions extends commonUtils {

	
	@Test(priority=0 , enabled =true)
	public void scrollAllProducts() throws InterruptedException {
		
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
        
        WebElement ele = driver.findElement(By.id("com.androidsample.generalstore:id/termsButton"));
((JavascriptExecutor)driver).executeScript("mobile:longClickGesture", ImmutableMap.of(
		"elementId",((RemoteWebElement)ele).getId(),
		"duration",5000));

   driver.findElement(By.id("android:id/button1")).click();
   driver.findElement(By.xpath("//android.widget.CheckBox[@text=\"Send me e-mails on discounts related to selected products in future\"]")).click();

driver.findElement(By.id("com.androidsample.generalstore:id/btnProceed")).click();
Thread.sleep(5000);
Set<String> contexts= driver.getContextHandles();

for(String eachContext:contexts)
{
	System.out.println(eachContext);
}

driver.context("WEBVIEW_com.androidsample.generalstore");
driver.findElement(By.id("input")).sendKeys("Mounika");
driver.findElement(By.id("input")).sendKeys(Keys.ENTER);
driver.context("NATIVE_APP");

	}
	
	
	
}
