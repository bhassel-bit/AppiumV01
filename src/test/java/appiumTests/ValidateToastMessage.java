package appiumTests;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class ValidateToastMessage
{
	@Test
	public void validateToastMessageTest() throws MalformedURLException, URISyntaxException
	  {
		//Appium Code
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("emulator-5554");
        options.setUdid("emulator-5554");
        options.setNoReset(false);	
		options.setApp(java.nio.file.Path.of("src", "test", "java", "resources", "General-Store.apk").toAbsolutePath().toString());
		AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options); 
		try {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//5 main identifiers in Appium are - xpath, id, classname, accessibilityId and androidUIAutomator
	
		
		//Click on Let's Shop
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/btnLetsShop\")")).click();
		
		// XPath - //tagname[@attribute="value"] - Formula for XPATH - Interview
		// question
		
	
		//Verify Toast Message - xpath - (//android.widget.Toast)[1]
		String toastMessage= driver.findElement(By.xpath("(//android.widget.Toast)[1]")).getAttribute("name");
		Assert.assertEquals(toastMessage, "Please enter your name");
		} finally {
            driver.quit();
        }
		
	  }
}
