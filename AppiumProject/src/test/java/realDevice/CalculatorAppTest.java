package realDevice;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class CalculatorAppTest {

    // Declare Appium driver
    private AppiumDriver<MobileElement> driver;

    // 🔹 BrowserStack credentials (replace with your own if needed)
    public static final String USERNAME = "anshumandas_d0wYlO";
    public static final String ACCESS_KEY = "EzpTpMUo8uVyAfLG5Pak";

    // 🔹 BrowserStack hub URL (used for connecting to BrowserStack cloud)
    public static final String HUB_URL = "http://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub";

    // 🔹 Uploaded Calculator app ID on BrowserStack
    private static final String APP_ID = "bs://e1aec1375ec7cd43d41b0e489b2b012a3e869084";

    // ---------------------------------------------------------------------
    // 🔧 Setup method - runs before the test
    // ---------------------------------------------------------------------
    @BeforeTest
    public void setUp() {
        try {
            // Create DesiredCapabilities to define device, platform, and app details
            DesiredCapabilities caps = new DesiredCapabilities();

            // Set the app to be tested (Calculator app uploaded to BrowserStack)
            caps.setCapability("app", APP_ID);

            // Define BrowserStack device and project configurations
            Map<String, Object> bstackOptions = new HashMap<>();
            bstackOptions.put("deviceName", "Google Pixel 7");
            bstackOptions.put("osVersion", "13.0");
            bstackOptions.put("projectName", "Calculator App Automation");
            bstackOptions.put("buildName", "BrowserStack Calculator Test");
            bstackOptions.put("sessionName", "Calculator Operations");

            // Add BrowserStack options to capabilities
            caps.setCapability("bstack:options", bstackOptions);

            // Define platform and automation engine
            caps.setCapability("platformName", "android");
            caps.setCapability("automationName", "UiAutomator2");

            // Initialize Appium driver and connect to BrowserStack cloud
            driver = new AppiumDriver<>(new URL(HUB_URL), caps);
            System.out.println("✅ Connected to BrowserStack and Calculator app launched successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Driver initialization failed!");
        }
    }

    // ---------------------------------------------------------------------
    // 🧮 Test method - performs calculator addition test
    // ---------------------------------------------------------------------
    @Test
    public void calculatorAdditionTest() throws InterruptedException {
        System.out.println("🔍 Starting Calculator addition test...");

        // Wait for the Calculator app to load
        Thread.sleep(3000);

        // Perform calculator button clicks for 5 + 3
        // (Ensure these IDs match your calculator app)
        driver.findElement(By.id("com.google.android.calculator:id/digit_5")).click();
        driver.findElement(By.id("com.google.android.calculator:id/op_add")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_3")).click();
        driver.findElement(By.id("com.google.android.calculator:id/eq")).click();

        // Fetch and print the result
        String result = driver.findElement(By.id("com.google.android.calculator:id/result_final")).getText();
        System.out.println("✅ Result of 5 + 3 = " + result);

        // Update session status in BrowserStack dashboard as PASSED
        driver.executeScript(
            "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\"passed\",\"reason\":\"Addition executed successfully\"}}"
        );
    }

    // ---------------------------------------------------------------------
    // 🧹 Teardown method - closes the session after the test
    // ---------------------------------------------------------------------
    @AfterTest
    public void tearDown() throws InterruptedException {
        // Wait briefly before quitting
        Thread.sleep(2000);

        // Quit driver and close BrowserStack session
        if (driver != null) {
            driver.quit();
            System.out.println("🧹 Calculator test finished. BrowserStack session closed.");
        }
    }
}
