package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {

    // Method to initialize and return a WebDriver instance based on browser name
    public static WebDriver getDriver(String browserName) {
        WebDriver driver = null; // Declare a WebDriver variable

        // Choose the browser based on the input name
        switch (browserName.toLowerCase()) {
            case "chrome":
                // Launch Chrome browser
                driver = new ChromeDriver();
                break;

            case "edge":
                // Launch Microsoft Edge browser
                driver = new EdgeDriver();
                break;

            case "firefox":
                // Launch Firefox browser
                driver = new FirefoxDriver();
                break;

            default:
                // Throw error if an unsupported browser name is provided
                throw new IllegalArgumentException("Browser not supported: " + browserName);
        }

        // Maximize browser window for better visibility
        driver.manage().window().maximize();

        // Open the target application URL
        driver.get("https://www.saucedemo.com/");

        // Return the initialized WebDriver instance
        return driver;
    }
}
