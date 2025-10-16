package mobileAutomation.ApiDemosApp;

import org.openqa.selenium.By;
import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import utils.commonUtils;

public class MultipleCheckBoxes extends commonUtils{
	
	@Test
	public void textDialogueBox() {
		
		driver.findElement(AppiumBy.accessibilityId("App")).click();
		driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
		driver.findElement(AppiumBy.accessibilityId("Repeat alarm")).click();
//		DeviceRotation landScape = new DeviceRotation(0,0,90);
//		driver.rotate(landScape);
		
		String[] days = {"Monday","Wednesday","Thursday","Friday","Saturday","Sunday"};
		for (String day : days) {
		  WebElement ele=  driver.findElement(AppiumBy.androidUIAutomator(
		        "new UiSelector().text(\"Every " + day + "\")" 
		    ));
		 // scrollToElement("Every " + day);
		  
		  ele.click();
		  
		}
		
		driver.findElement(By.id("android:id/button1")).click();
	}
	

}
