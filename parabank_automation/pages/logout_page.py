from selenium.webdriver.common.by import By
from .base_page import BasePage

class LogoutPage(BasePage):
    """
    Represents the Logout functionality of the ParaBank application.
    Inherits from BasePage to reuse the shared WebDriver instance.
    """

    def logout(self):
        """
        Logs the user out of the ParaBank application.
        Steps:
        1. Click on the 'Log Out' link
        2. Print confirmation message
        """

        # Step 1: Click on the "Log Out" link from the navigation bar
        self.driver.find_element(By.LINK_TEXT, "Log Out").click()

        # Step 2: Log the successful logout action
        print("[INFO] Logged out successfully.")
