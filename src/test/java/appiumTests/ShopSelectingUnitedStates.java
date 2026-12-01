package appiumTests;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class ShopSelectingUnitedStates {
	@Test
	public void ShopSelectingUnitedStatesTest() throws MalformedURLException, URISyntaxException, InterruptedException {
		// Appium Code
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("emulator-5554");
        options.setUdid("emulator-5554");
        options.setNoReset(false);
		options.setApp(java.nio.file.Path.of("src", "test", "java", "resources", "General-Store.apk").toAbsolutePath().toString());
		AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		try {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// ========================================================
		// STEP 3: Scroll to "United States" in Country Dropdown
		// ========================================================

		/*
		 * UiScrollable is an Android UiAutomator class used to scroll through lists and
		 * find elements not currently visible on the screen.
		 *
		 * Explanation:
		 *
		 * 1. AppiumBy.androidUIAutomator(...) Executes an Android UiAutomator
		 * expression.
		 *
		 * 2. new UiScrollable(...) Creates an object for scrolling within a container.
		 *
		 * 3. new UiSelector().scrollable(true) Finds a UI container that supports
		 * scrolling.
		 *
		 * 4. setAsVerticalList() Specifies that the list scrolls vertically.
		 *
		 * 5. setMaxSearchSwipes(100) Allows up to 100 search swipes while looking for
		 * the target element.
		 *
		 * 6. scrollIntoView(...) Scrolls until the matching element is visible.
		 *
		 * 7. new UiSelector().text("United States") Finds an element with the exact
		 * displayed text.
		 *
		 * In simple terms: Scroll through the country list until "United States"
		 * becomes visible.
		 */

		driver.findElement(AppiumBy
				.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".setAsVerticalList()"
						+ ".setMaxSearchSwipes(100)" + ".scrollIntoView(new UiSelector().text(\"United States\"))"));

		
		// Click on United States
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"United States\")")).click();

		// 5 main identifiers in Appium are - xpath, id, classname, accessibilityId and
		// androidUIAutomator
		// Enter my name
		driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/nameField\")"))
				.sendKeys("Brook");
        if (driver.isKeyboardShown()) driver.hideKeyboard();

		// Click on Let's Shop
		driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/btnLetsShop\")"))
				.click();

		// Verify Products Page
		String products = driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"com.androidsample.generalstore:id/toolbar_title\")"))
				.getText();

		Assert.assertEquals(products, "Products");
		} finally {
            driver.quit();
        }

	}

}
