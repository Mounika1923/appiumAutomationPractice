package utils;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class commonUtils {
	public AppiumDriverLocalService service;
	public  UiAutomator2Options options;
	public  AndroidDriver driver;
	@BeforeMethod
	public void setUpAppium() throws MalformedURLException {
		  service = new AppiumServiceBuilder()
	                .withAppiumJS(new File("C:\\Users\\Vamsi\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
	                .withIPAddress("127.0.0.1")
	                .usingPort(4723)
	                .withTimeout(Duration.ofSeconds(320))
	                .withArgument(() -> "--allow-insecure", "*:chromedriver_autodownload")
	                .build();
		  
		service.start();
		
		options = new UiAutomator2Options();
		options.setDeviceName("mounikaEmulator");
		options.setApp("C:\\Users\\Vamsi\\mobileAutomationPractice\\appiumAutomation\\src\\test\\java\\resources\\General-Store.apk");
		options.setAppWaitActivity("com.androidsample.generalstore.SplashActivity");
        options.setAutoGrantPermissions(true);
        options.setCapability("appium:newCommandTimeout", 60);
        options.setCapability("appium:adbExecTimeout", 60000);
        options.setCapability("appium:uiautomator2ServerInstallTimeout", 60000);
     // options.setCapability("chromedriverExecutableDir", "C:\\Users\\Vamsi\\Downloads\\chromedriver_win32");
        //options.setChromedriverExecutable(":\\Users\\Vamsi\\Downloads\\chromedriver_win32\\chromedriver.exe");
		driver = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	
	
	public void longPressAction(WebElement ele)
	{
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
				"elementId",((RemoteWebElement)ele).getId(),
				"Duration",2000));
	}
	
	public void scrollToElement(String eletext)
	{
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(textContains(\"" + eletext + "\"));"));
	}
	
	public void scrollToEnd()
	{
		boolean canScrollMore ;
		do {
			canScrollMore=(boolean) ((JavascriptExecutor)driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				"left",100,"top",100,"width",200,"height",200,"direction","down",
				"percent",3.0));
		}while(canScrollMore);
	}
	
	
	public void scrollToTop()
	{
		boolean canScrollMore;
		do {
	        canScrollMore = (boolean) ((JavascriptExecutor) driver).executeScript(
	            "mobile: scrollGesture", 
	            ImmutableMap.of(
	                "left", 100,
	                "top", 100,
	                "width", 200,
	                "height", 200,
	                "direction", "up",
	                "percent", 3.0, // Use 100% instead of 300% for a controlled scroll
	                "speed", 1500 // Optional: Slower speed can be more reliable
	            ));
		}while(canScrollMore);
	}
	
	public void swipeAction(WebElement ele,String direction)
	{
		((JavascriptExecutor)driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
				"elementId",((RemoteWebElement)ele).getId(),
				"direction",direction,
				"percent",0.75
				));
	}
	
	public void dragGesture(WebElement ele)
	{
		((JavascriptExecutor)driver).executeScript("mobile: dragGesture",ImmutableMap.of(
				"elementId",((RemoteWebElement)ele).getId(),
				"endX",475,
				"endY",424
				));
	}
	@AfterClass
	public void tearDown() {
		driver.quit();
		service.stop();
		
	}

}
