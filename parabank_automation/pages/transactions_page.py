from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException
import time

class TransactionsPage:
    def __init__(self, driver):
        # Initialize the TransactionsPage with the WebDriver instance
        self.driver = driver
        # Explicit wait to handle synchronization issues (max 15 seconds)
        self.wait = WebDriverWait(driver, 15)

    def find_transactions(self, data):
        """
        Finds transactions based on the given amount and then logs out.
        Steps:
        1. Navigate to 'Find Transactions' page
        2. Enter the amount from test data
        3. Click 'Find Transactions' button
        4. Wait for transaction results
        5. Pause for viewing results
        6. Log out safely
        """

        # Step 1: Navigate to the "Find Transactions" page
        print("Navigating to Find Transactions page...")
        self.wait.until(EC.element_to_be_clickable((By.LINK_TEXT, "Find Transactions"))).click()

        # Step 2: Wait for the amount input field to be visible and ready for input
        self.wait.until(EC.presence_of_element_located((By.ID, "amount")))
        print(f"Searching transactions by amount: {data['amount']}")

        # Step 3: Clear any existing text and enter the desired amount
        amount_box = self.driver.find_element(By.ID, "amount")
        amount_box.clear()
        amount_box.send_keys(data['amount'])

        # Step 4: Click on the "Find Transactions" button using its ID
        print("Clicking the 'Find Transactions' button...")
        find_btn = self.wait.until(EC.element_to_be_clickable((By.ID, "findByAmount")))
        find_btn.click()

        # Step 5: Wait for the transactions results table to appear
        print("Waiting for transaction results to load...")
        results_visible = False
        try:
            self.wait.until(EC.presence_of_element_located((By.ID, "transactionTable")))
            results_visible = True
            print("[INFO] Transactions table found.")
        except TimeoutException:
            print("[WARN] Transaction table not found. It might be empty.")

        # Step 6: Pause for a few seconds to visually confirm the results before logging out
        if results_visible:
            print("[PAUSE] Viewing transactions for 5 seconds before logging out...")
            time.sleep(5)
        else:
            print("[PAUSE] Waiting 3 seconds before logging out (no results).")
            time.sleep(3)

        # Step 7: Attempt to log out after viewing the transactions
        print("[STEP] Logging out after viewing transactions...")
        try:
            logout_link = self.wait.until(EC.element_to_be_clickable((By.LINK_TEXT, "Log Out")))
            logout_link.click()
            print("[INFO] Logged out successfully.\n")
        except TimeoutException:
            print("[ERROR] Log Out link not found — possibly already logged out.")
