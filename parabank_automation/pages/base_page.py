from selenium.common.exceptions import NoAlertPresentException

class BasePage:
    def __init__(self, driver):
        # Initialize the BasePage with the WebDriver instance
        # This allows all page classes inheriting from BasePage to use the same driver
        self.driver = driver

    def handle_alert(self):
        """
        Handles browser alerts (pop-ups).
        - Switches to the alert if present
        - Prints the alert text for debugging/logging
        - Accepts (closes) the alert
        - If no alert is present, it safely ignores the exception
        """
        try:
            # Switch the WebDriver’s focus to the alert
            alert = self.driver.switch_to.alert
             # Log the alert text for reference
            print(f"[INFO] Alert: {alert.text}")
                # Accept (click OK) on the alert
            alert.accept()
        except NoAlertPresentException:
              # If no alert is found, do nothing and continue
            pass
