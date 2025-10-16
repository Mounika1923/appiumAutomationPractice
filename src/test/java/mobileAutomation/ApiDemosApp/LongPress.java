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

public class LongPress extends commonUtils{
	
	@Test
public void longPressGesture() throws InterruptedException {
	
		scrollToElement("Views");
driver.findElement(AppiumBy.accessibilityId("Views")).click();

	driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
	driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc='1. Custom Adapter']")).click();
	WebElement peoplenames = driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']"));
	
	longPressAction(peoplenames);
	Thread.sleep(3000);
	
	WebElement sampleMenuTitle= driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Sample menu\"]"));
	Assert.assertTrue(sampleMenuTitle.isDisplayed());
	Assert.assertEquals(sampleMenuTitle.getText(), "Sample menu");
//	
	
}

}
