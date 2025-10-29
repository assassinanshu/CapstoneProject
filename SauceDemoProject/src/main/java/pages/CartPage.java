package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    WebDriver driver;            // WebDriver instance for browser interaction
    WebDriverWait wait;          // Explicit wait to handle dynamic web elements

    // Locator for the checkout button on the cart page
    By checkoutButton = By.id("checkout");

    // Constructor to initialize WebDriver and WebDriverWait
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Method to perform checkout action
    public void checkout() {
        try {
            // Wait until the checkout button becomes clickable
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));

            // Click on the checkout button to proceed
            button.click();
            System.out.println("✅ Proceeded to checkout page successfully.");
        } catch (Exception e) {
            // Handle cases where the button is not found or not clickable
            System.out.println("⚠️ Checkout button not found or clickable. Possible popup interference.");
            e.printStackTrace();
        }
    }
}
