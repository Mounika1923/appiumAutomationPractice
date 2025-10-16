package mobileAutomation.ApiDemosApp;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.nativekey.PressesKey;
import utils.commonUtils;

public class AlertsWithTextBoxes extends commonUtils{
	
	@Test
	public void textDialogueBox() throws InterruptedException, IOException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

//		driver.findElement(AppiumBy.accessibilityId("App")).click();
//		driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
//		Runtime.getRuntime().exec("adb shell input keyevent KEYCODE_BACK");
//		wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Alert Dialogs"))).click();
//	    driver.findElement(AppiumBy.accessibilityId("Text Entry dialog")).click();
		
		((JavascriptExecutor)driver).executeScript("mobile: startActivity", ImmutableMap.of(
				"intent","io.appium.android.apis/io.appium.android.apis.app.AlertDialogSamples"
				));
		driver.findElement(AppiumBy.accessibilityId("Text Entry dialog")).click();
	    driver.setClipboardText("mounika");
        driver.findElement(By.id("io.appium.android.apis:id/username_edit")).sendKeys(driver.getClipboardText());
        Runtime.getRuntime().exec("adb shell input keyevent KEYCODE_ENTER");
       // Runtime.getRuntime().exec("adb shell input keyevent KEYCODE_HOME");
      Thread.sleep(3000);
    	driver.findElement(By.id("io.appium.android.apis:id/password_edit")).sendKeys("kilaru");
   	driver.findElement(By.id("android:id/button1")).click();
		
		
	}
	

}
