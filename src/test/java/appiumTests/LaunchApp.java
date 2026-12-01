package appiumTests;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class LaunchApp 
{
   
@Test	
 public void LaunchAppTest() throws MalformedURLException, URISyntaxException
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
	String homePage = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Your Name\"]")).getText();
	//System.out.println(homePage);
	Assert.assertEquals(homePage, "Your Name");
	} finally {
            driver.quit();
        }
	
  }
	
	
}
