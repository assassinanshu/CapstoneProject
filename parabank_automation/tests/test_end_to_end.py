import pytest, time
from utils.csv_reader import read_csv
from utils.json_utils import save_user
from pages.register_page import RegisterPage
from pages.billpay_page import BillPayPage
from pages.transactions_page import TransactionsPage

class TestEndToEnd:
    """
    End-to-end test case for ParaBank:
    1. Register a new user
    2. Perform Bill Payment
    3. Find Transactions
    4. Log out
    """

    def test_end_to_end(self, setup):
        # Initialize WebDriver from fixture (cross-browser setup)
        driver = setup

        # STEP 1: Read test data from CSV files
        print("\n[STEP 1] Reading test data...")
        reg_data = read_csv("data/registration.csv")[0]   # Registration details
        bill_data = read_csv("data/billpay.csv")[0]       # Bill payment details
        trans_data = read_csv("data/transactions.csv")[0] # Transaction details
        time.sleep(1)

        # STEP 2: Register a new user
        print("[STEP 2] Registering new user...")
        reg_page = RegisterPage(driver)        # Initialize Register Page object
        user_data = reg_page.register_new_user(reg_data)  # Perform registration
        save_user(user_data)                   # Save registered user details in JSON
        time.sleep(3)

        # STEP 3: Pay a bill
        print("[STEP 3] Paying a bill...")
        bill_page = BillPayPage(driver)        # Initialize Bill Pay Page object
        bill_page.pay_bill(bill_data)          # Perform bill payment
        time.sleep(3)

        # STEP 4: Find transactions and then log out
        print("[STEP 4] Finding transactions and logging out...")
        trans_page = TransactionsPage(driver)  # Initialize Transactions Page object
        trans_page.find_transactions(trans_data)  # Find transactions and log out
