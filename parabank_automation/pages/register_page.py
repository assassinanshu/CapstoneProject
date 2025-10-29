import time
from selenium.webdriver.common.by import By
from .base_page import BasePage

class RegisterPage(BasePage):

    def register_new_user(self, data):
        """
        Registers a new user on the ParaBank website using the details from 'data' dictionary.
        Inherits from BasePage to use the shared WebDriver instance and common methods.
        """

        # Navigate to the registration page
        print("Navigating to Registration page...")
        self.driver.find_element(By.LINK_TEXT, "Register").click()
        time.sleep(3)

        # Generate a unique username using the current timestamp
        # This prevents registration errors if the same test runs multiple times
        data['username'] = f"{data['username']}_{int(time.time())}"

        # Fill the registration form with user data
        print("Filling registration form...")
        self.driver.find_element(By.NAME, "customer.firstName").send_keys(data['firstname'])
        self.driver.find_element(By.NAME, "customer.lastName").send_keys(data['lastname'])
        self.driver.find_element(By.NAME, "customer.address.street").send_keys(data['address'])
        self.driver.find_element(By.NAME, "customer.address.city").send_keys(data['city'])
        self.driver.find_element(By.NAME, "customer.address.state").send_keys(data['state'])
        self.driver.find_element(By.NAME, "customer.address.zipCode").send_keys(data['zipcode'])
        self.driver.find_element(By.NAME, "customer.phoneNumber").send_keys(data['phone'])
        self.driver.find_element(By.NAME, "customer.ssn").send_keys(data['ssn'])
        self.driver.find_element(By.NAME, "customer.username").send_keys(data['username'])
        self.driver.find_element(By.NAME, "customer.password").send_keys(data['password'])
        self.driver.find_element(By.NAME, "repeatedPassword").send_keys(data['password'])
        time.sleep(2)

        # Submit the registration form
        print("Submitting registration...")
        self.driver.find_element(By.CSS_SELECTOR, "input[value='Register']").click()
        time.sleep(3)

        # Handle any alert popup that may appear after registration
        self.handle_alert()

        # Log the successful registration
        print(f"[INFO] Registered & logged in as: {data['username']}")

        # Return the updated data dictionary (with unique username)
        return data
