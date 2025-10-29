from selenium.webdriver.common.by import By
import time

class BillPayPage:
    def __init__(self, driver):
        # Initialize the BillPayPage with the WebDriver instance
        # This allows interaction with web elements on the Bill Pay page
        self.driver = driver

    def pay_bill(self, data):
        """
        Performs the Bill Payment process using the data provided.
        Steps:
        1. Navigate to Bill Pay page
        2. Fill in the payee and payment details
        3. Submit the form and verify successful payment
        """

        # Step 1: Navigate to the Bill Pay page
        print("Navigating to Bill Pay page...")
        self.driver.find_element(By.LINK_TEXT, "Bill Pay").click()
        time.sleep(3)

        # Step 2: Fill the Bill Payment form with payee and payment details
        print("Filling Bill Payment form...")
        self.driver.find_element(By.NAME, "payee.name").send_keys(data['payee_name'])
        self.driver.find_element(By.NAME, "payee.address.street").send_keys(data['address'])
        self.driver.find_element(By.NAME, "payee.address.city").send_keys(data['city'])
        self.driver.find_element(By.NAME, "payee.address.state").send_keys(data['state'])
        self.driver.find_element(By.NAME, "payee.address.zipCode").send_keys(data['zipcode'])
        self.driver.find_element(By.NAME, "payee.phoneNumber").send_keys(data['phone'])
        self.driver.find_element(By.NAME, "payee.accountNumber").send_keys(data['account'])
        self.driver.find_element(By.NAME, "verifyAccount").send_keys(data['account'])
        self.driver.find_element(By.NAME, "amount").send_keys(data['amount'])
        time.sleep(1)

        # Step 3: Submit the Bill Payment form
        print("Submitting Bill Payment...")
        self.driver.find_element(By.CSS_SELECTOR, "input[value='Send Payment']").click()
        time.sleep(3)

        # Step 4: Validate the successful payment message
        assert "Bill Payment Complete" in self.driver.page_source

        # Step 5: Log success confirmation
        print("[INFO] Bill paid successfully.")
