package mobileAutomation.ApiDemosApp;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import utils.commonUtils;

public class Swipe extends commonUtils {

	@Test
	public void swipeGesture() {
		
scrollToElement("Views");
driver.findElement(AppiumBy.accessibilityId("Views")).click();
scrollToElement("Gallery");
driver.findElement(AppiumBy.accessibilityId("Gallery")).click();
driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"1. Photos\"]")).click();
WebElement firstPhoto = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(0)"));
Assert.assertEquals(firstPhoto.getAttribute("focusable"), "true");
swipeAction(firstPhoto,"left");

Assert.assertEquals(firstPhoto.getAttribute("focusable"), "false");



	}
}
