from selenium.webdriver.common.by import By
import time

class LoginPage:
    def __init__(self, driver):
        # Initialize the LoginPage with the WebDriver instance
        # This allows all methods in this class to interact with the browser
        self.driver = driver

    def login(self, username, password):
        """
        Logs in to the ParaBank application using provided credentials.
        Performs field input, button click, and verifies successful login.
        """

        # Enter the username into the username input field
        self.driver.find_element(By.NAME, "username").send_keys(username)

        # Enter the password into the password input field
        self.driver.find_element(By.NAME, "password").send_keys(password)

        # Click the "Log In" button to submit the form
        self.driver.find_element(By.CSS_SELECTOR, "input[value='Log In']").click()

        # Wait for a few seconds to allow page loading
        time.sleep(2)

        # Verify successful login by checking that "Accounts Overview" appears in the page source
        assert "Accounts Overview" in self.driver.page_source

        # Log confirmation message for successful login
        print("[INFO] Logged in successfully.")
