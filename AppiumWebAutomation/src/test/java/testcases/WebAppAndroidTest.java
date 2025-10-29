package testcases;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import utils.BrowserStackSetup;   // ✅ Sets up driver capabilities & connection to BrowserStack
import utils.Constant;           // ✅ Contains URLs, credentials, and other constants

public class WebAppAndroidTest {

    private AppiumDriver<MobileElement> driver;

    @BeforeTest
    public void setUp() {
        // 🔹 Initialize AppiumDriver for Android via BrowserStackSetup factory
        driver = BrowserStackSetup.createDriver("android");

        // 🔹 Launch the web app using constant URL
        driver.get(Constant.APP_URL);
        System.out.println("🌐 Opened " + Constant.APP_URL + " on Android");
    }

    @Test
    public void testLoginAndroid() {
        try {
            // 🔹 Wait for elements to load (explicit wait)
            WebDriverWait wait = new WebDriverWait(driver, 25);

            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            System.out.println("🌐 Page loaded on Android");

            // 🔹 Multiple locator strategies for username field (fallback system)
            By[] usernameLocators = {
                By.name("username"),
                By.xpath("//input[@placeholder='Username']"),
                By.xpath("//input[contains(@name,'user')]"),
                By.xpath("//input[contains(@id,'user')]")
            };

            MobileElement username = null;
            for (By loc : usernameLocators) {
                try {
                    username = (MobileElement) wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
                    System.out.println("✅ Android: found username using: " + loc);
                    break;
                } catch (Exception ignored) {}
            }
            if (username == null) throw new Exception("Username field NOT found (Android)");

            // 🔹 Multiple locator strategies for password field
            By[] passwordLocators = {
                By.name("password"),
                By.xpath("//input[@placeholder='Password']"),
                By.xpath("//input[contains(@type,'password')]")
            };

            MobileElement password = null;
            for (By loc : passwordLocators) {
                try {
                    password = (MobileElement) wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
                    System.out.println("✅ Android: found password using: " + loc);
                    break;
                } catch (Exception ignored) {}
            }
            if (password == null) throw new Exception("Password field NOT found (Android)");

            // 🔹 Multiple locator strategies for login button
            By[] loginLocators = {
                By.xpath("//button[contains(.,'Login')]"),
                By.xpath("//button[normalize-space()='Login']"),
                By.xpath("//input[@type='submit']"),
                By.xpath("//button[contains(@class,'orangehrm-login-button')]")
            };

            MobileElement loginBtn = null;
            for (By loc : loginLocators) {
                try {
                    loginBtn = (MobileElement) wait.until(ExpectedConditions.elementToBeClickable(loc));
                    System.out.println("✅ Android: found login button using: " + loc);
                    break;
                } catch (Exception ignored) {}
            }
            if (loginBtn == null) throw new Exception("Login button NOT found (Android)");

            // 🔹 Perform the login
            username.clear();
            username.sendKeys("Admin");
            password.clear();
            password.sendKeys("admin123");
            loginBtn.click();

            System.out.println("🎉 Android: login clicked");

            // 🔹 Mark BrowserStack session as passed
            driver.executeScript(
                "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\"passed\",\"reason\":\"Android login succeeded\"}}"
            );

        } catch (Exception e) {
            // ❌ Handle failure, mark session failed in BrowserStack
            System.err.println("❌ Android test failed: " + e.getMessage());
            e.printStackTrace();
            try {
                driver.executeScript(
                    "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\":\"failed\",\"reason\":\"" 
                    + e.getMessage().replace("\"","'") + "\"}}"
                );
            } catch (Exception ignore) {}

            // Optional: rethrow to ensure TestNG marks the test as failed
            throw new RuntimeException(e);
        }
    }

    @AfterTest
    public void tearDown() {
        // 🔹 Quit driver and end session
        if (driver != null) {
            driver.quit();
            System.out.println("🧹 Android session closed.");
        }
    }
}
