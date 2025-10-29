package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;
import utils.CSVUtils;

import java.util.List;
import java.util.Map;

public class PlaceOrderTest {

    WebDriver driver;

    // 🔹 Data Provider — reads order data from CSV for data-driven testing
    @DataProvider(name = "orderData")
    public Object[][] orderData() {
        // Define default CSV path
        String filePath = System.getProperty("user.dir") + "/src/test/resources/testdata/orders.csv";

        // Fallback in case CSV is stored elsewhere
        java.io.File file = new java.io.File(filePath);
        if (!file.exists()) {
            filePath = System.getProperty("user.dir") + "/resources/testdata/orders.csv";
            System.out.println("⚠️ Using fallback path: " + filePath);
        }

        // Return empty array if CSV file not found
        if (!new java.io.File(filePath).exists()) {
            System.err.println("❌ CSV File not found at: " + filePath);
            return new Object[0][0];
        }

        // Read all CSV rows and convert each row into a test iteration
        List<Map<String, String>> data = CSVUtils.readCSV(filePath);
        Object[][] testData = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) {
            testData[i][0] = data.get(i);
        }
        return testData;
    }

    // 🔹 Main End-to-End Test — logs in, adds items, checks out, verifies order
    @Test(dataProvider = "orderData")
    public void testPlaceOrder(Map<String, String> data) throws InterruptedException {
        String browser = data.get("Browser");
        setup(browser); // Initialize driver based on browser type

        driver.get("https://www.saucedemo.com/");

        // ✅ Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(data.get("Username"), "secret_sauce");

        // ✅ Step 2: Add Items to Cart
        HomePage homePage = new HomePage(driver);
        homePage.addToCart(data.get("Item1"));
        homePage.addToCart(data.get("Item2"));
        homePage.goToCart();

        // ✅ Step 3: Proceed to Checkout
        CartPage cartPage = new CartPage(driver);
        cartPage.checkout();

        // ✅ Step 4: Fill in Checkout Information
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCheckoutInformation(
                data.get("CheckoutFirstName"),
                data.get("CheckoutLastName"),
                data.get("ZipCode")
        );

        // ✅ Step 5: Complete Purchase
        checkoutPage.finishOrder();

        // ✅ Step 6: Verify that order confirmation message is displayed
        boolean success = driver.getPageSource().contains("Thank you for your order!");
        Assert.assertTrue(success, "❌ Order was not successful!");

        // ✅ Step 7: Log out from burger menu (if visible)
        try {
            driver.findElement(org.openqa.selenium.By.id("react-burger-menu-btn")).click();
            driver.findElement(org.openqa.selenium.By.id("logout_sidebar_link")).click();
            System.out.println("✅ Logged out successfully");
        } catch (Exception e) {
            System.out.println("⚠️ Logout skipped (menu not visible): " + e.getMessage());
        }

        // ✅ Step 8: Close browser session
        driver.quit();
    }

    // 🔹 Browser Setup — handles configuration for Chrome and Edge
    public void setup(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();

            // Disable various browser popups and autofill services
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-infobars");
            options.addArguments("--start-maximized");
            options.addArguments("--no-default-browser-check");
            options.addArguments("--disable-autofill-keyboard-accessory-view");
            options.addArguments("--incognito");

            // Disable Chrome password manager and autofill prompts
            options.setExperimentalOption("prefs", Map.of(
                    "credentials_enable_service", false,
                    "profile.password_manager_enabled", false,
                    "profile.password_manager_leak_detection", false
            ));

            driver = new ChromeDriver(options);
            System.out.println("🚀 Running in Chrome");

        } else if (browser.equalsIgnoreCase("edge")) {
            EdgeOptions options = new EdgeOptions();

            // Edge browser configuration for consistent automation behavior
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--no-default-browser-check");
            options.addArguments("--disable-infobars");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-autofill-keyboard-accessory-view");
            options.addArguments("--inprivate");

            // Disable password and autofill services in Edge
            options.setExperimentalOption("prefs", Map.of(
                    "credentials_enable_service", false,
                    "profile.password_manager_enabled", false,
                    "profile.password_manager_leak_detection", false,
                    "autofill.profile_enabled", false,
                    "autofill.credit_card_enabled", false
            ));

            driver = new EdgeDriver(options);
            System.out.println("🚀 Running in Edge");

        } else {
            // Throw exception if unsupported browser is provided
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }
}
