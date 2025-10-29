from selenium import webdriver
from webdriver_manager.chrome import ChromeDriverManager
from webdriver_manager.microsoft import EdgeChromiumDriverManager

def get_driver(browser):
    """
    Initializes and returns a WebDriver instance based on the selected browser.

    Args:
        browser (str): The browser name ("chrome" or "edge").

    Returns:
        WebDriver: An instance of the requested browser driver.

    Raises:
        ValueError: If the provided browser name is not supported.
    """

    # Launch Chrome browser if selected
    if browser == "chrome":
        return webdriver.Chrome()

    # Launch Microsoft Edge browser if selected
    elif browser == "edge":
        return webdriver.Edge()

    # Handle invalid or unsupported browser names
    else:
        raise ValueError("Unsupported browser")
