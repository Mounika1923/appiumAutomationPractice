package mobileAutomation.ApiDemosApp;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import utils.commonUtils;

public class PopUPWithOkAndCancel extends commonUtils{
	
	@Test
	public void okCancelMsg() {
		
		driver.findElement(AppiumBy.accessibilityId("App")).click();
		driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
		driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with a message")).click();
		String alretTitle = driver.findElement(By.id("android:id/alertTitle")).getText();
		System.out.println(alretTitle);
		driver.findElement(By.id("android:id/button1")).click();
	}
	

}
