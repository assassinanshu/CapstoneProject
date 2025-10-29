package utils;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class BrowserStackSetup {

    // 🔹 Method to initialize an AppiumDriver for Android or iOS on BrowserStack
    public static AppiumDriver<MobileElement> createDriver(String platform) {
        try {
            // Create a new DesiredCapabilities object to define test environment
            DesiredCapabilities caps = new DesiredCapabilities();

            // Create a map to hold BrowserStack-specific options
            Map<String, Object> bstackOptions = new HashMap<>();

            // -----------------------------------------------------------------
            // ⚙️ Platform-specific setup for Android or iOS
            // -----------------------------------------------------------------
            if (platform.equalsIgnoreCase("android")) {
                // Set Android device and OS version
                bstackOptions.put("deviceName", "Google Pixel 7");
                bstackOptions.put("osVersion", "13.0");

                // Use Chrome browser for Android tests
                caps.setCapability("browserName", "chrome");

            } else if (platform.equalsIgnoreCase("ios")) {
                // Set iOS device and OS version
                bstackOptions.put("deviceName", "iPhone 14");
                bstackOptions.put("osVersion", "16");

                // Use Safari browser for iOS tests
                caps.setCapability("browserName", "safari");
            }

            // -----------------------------------------------------------------
            // 🧩 BrowserStack project configuration details
            // -----------------------------------------------------------------
            bstackOptions.put("projectName", "OrangeHRM WebApp Automation");
            bstackOptions.put("buildName", "BrowserStack WebApp Build");
            bstackOptions.put("sessionName", platform + " Web Test");

            // ⚠️ Note: The following line is intentionally commented out
            // because it can cause schema validation errors on BrowserStack.
            // bstackOptions.put("browserstack.local", "false");

            // Add the BrowserStack options to capabilities
            caps.setCapability("bstack:options", bstackOptions);

            // Set platform name for Appium (Android or iOS)
            caps.setCapability("platformName", platform.equalsIgnoreCase("android") ? "android" : "ios");

            // -----------------------------------------------------------------
            // 🚀 Initialize AppiumDriver using BrowserStack HUB URL
            // -----------------------------------------------------------------
            AppiumDriver<MobileElement> driver = new AppiumDriver<>(new URL(Constant.HUB_URL), caps);

            // Log success message when driver session starts
            System.out.println("✅ " + platform + " session started successfully.");
            return driver;

        } catch (Exception e) {
            // Print stack trace for debugging and throw an error
            e.printStackTrace();
            throw new RuntimeException("❌ " + platform + " driver initialization failed!");
        }
    }
}
