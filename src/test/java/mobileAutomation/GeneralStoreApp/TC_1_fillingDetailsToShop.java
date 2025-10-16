package mobileAutomation.GeneralStoreApp;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import utils.commonUtils;

public class TC_1_fillingDetailsToShop extends commonUtils {

	
	@Test(priority=0 , enabled =true)
	public void fillForm() {
		
		driver.findElement(By.id("android:id/text1")).click();
		scrollToElement("Argentina");
		driver.findElement(By.xpath("//android.widget.TextView[@text='Argentina']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Mounika");
        driver.hideKeyboard();
        driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		
	}
	
	@Test(priority=1,enabled =true)
	public void validateErrorMessage() {
		
		driver.findElement(By.id("android:id/text1")).click();
		scrollToElement("Argentina");
		driver.findElement(By.xpath("//android.widget.TextView[@text='Argentina']")).click();
		//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Mounika");
        //driver.hideKeyboard();
        driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
        driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
       String toastmsg=driver.findElement(By.xpath("//android.widget.Toast[@text='Please enter your name']")).getAttribute("name");
       Assert.assertEquals(toastmsg, "please enter");
		
	}
	
}
