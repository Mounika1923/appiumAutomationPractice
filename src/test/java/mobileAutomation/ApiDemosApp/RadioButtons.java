package mobileAutomation.ApiDemosApp;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import utils.commonUtils;

public class RadioButtons extends commonUtils{
	
	@Test
	public void choiceListRadioButtons() {
		
		driver.findElement(AppiumBy.accessibilityId("App")).click();
		driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
		driver.findElement(AppiumBy.accessibilityId("Single choice list")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Traffic\")")).click();
		driver.findElement(By.id("android:id/button1")).click();

	}
	

}
