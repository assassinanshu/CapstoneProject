package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;               // WebDriver instance for interacting with the browser
    private WebDriverWait wait;             // Explicit wait to handle synchronization

    // Locators for checkout page elements
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By zipCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By checkoutHeader = By.xpath("//span[text()='Checkout: Your Information']");

    // Constructor initializes driver and explicit wait
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Helper method to simulate slow typing — useful for browsers like Edge that may lose focus
    private void typeSlowly(WebElement element, String text) {
        element.clear(); // Clear any pre-filled value
        for (char c : text.toCharArray()) {
            element.sendKeys(String.valueOf(c)); // Type each character
            try {
                Thread.sleep(150); // Small delay between keystrokes
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // Restore interrupted status
            }
        }
    }

    // Method to enter checkout information (first name, last name, and ZIP code)
    public void enterCheckoutInformation(String firstName, String lastName, String zipCode) {
        // Wait until the checkout header is visible — ensures the page is loaded
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutHeader));

        // Wait until each input field becomes clickable
        WebElement first = wait.until(ExpectedConditions.elementToBeClickable(firstNameField));
        WebElement last = wait.until(ExpectedConditions.elementToBeClickable(lastNameField));
        WebElement zip = wait.until(ExpectedConditions.elementToBeClickable(zipCodeField));

        // Click and type slowly into each field to prevent input loss (especially in Edge)
        first.click();
        typeSlowly(first, firstName);

        last.click();
        typeSlowly(last, lastName);

        zip.click();
        typeSlowly(zip, zipCode);

        // Click the Continue button to proceed
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    // Method to finish the checkout process
    public void finishOrder() {
        try {
            // Try clicking the Finish button normally
            WebElement finishBtn = wait.until(ExpectedConditions.elementToBeClickable(finishButton));
            finishBtn.click();
        } catch (Exception e) {
            // Handle case where button is not clickable (e.g., due to timing or focus issue)
            System.out.println("⚠️ Retry clicking Finish due to Edge timing issue");
            WebElement finishBtn = driver.findElement(finishButton);

            // Use JavaScript to force a click if the normal click fails
            ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", finishBtn);
        }
    }
}
