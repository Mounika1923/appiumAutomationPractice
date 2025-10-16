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

public class commonUtilsBrowser {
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
        options.setAutoGrantPermissions(true);
        options.setCapability("appium:newCommandTimeout", 60);
        options.setCapability("appium:adbExecTimeout", 60000);
        options.setCapability("appium:uiautomator2ServerInstallTimeout", 60000);
        options.setCapability("browser", "chrome");
		driver = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30)); //global timeout
	}
	
	
	@AfterClass
	public void tearDown() {
		driver.quit();
		service.stop();
		
	}

}
