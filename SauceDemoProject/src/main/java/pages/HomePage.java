package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver; // WebDriver instance to control the browser

    // Constructor to initialize the WebDriver
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Method to add a specific item to the cart based on its name
    public void addToCart(String itemName) {
        // Locate the item by its visible text and click its corresponding "Add to Cart" button
        driver.findElement(By.xpath("//div[text()='" + itemName + "']/ancestor::div[@class='inventory_item']//button")).click();
    }

    // Method to navigate to the shopping cart page
    public void goToCart() {
        // Click on the shopping cart icon link
        driver.findElement(By.className("shopping_cart_link")).click();
    }
}
