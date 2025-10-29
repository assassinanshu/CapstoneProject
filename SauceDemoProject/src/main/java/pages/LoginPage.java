package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver; // WebDriver instance for browser control

    // Constructor to initialize the WebDriver
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators for the login page elements
    By usernameField = By.id("user-name");   // Username input field
    By passwordField = By.id("password");    // Password input field
    By loginButton = By.id("login-button");  // Login button

    // Method to perform login action
    public void login(String username, String password) {
        // Enter the username
        driver.findElement(usernameField).sendKeys(username);

        // Enter the password
        driver.findElement(passwordField).sendKeys(password);

        // Click the login button to submit credentials
        driver.findElement(loginButton).click();
    }
}
