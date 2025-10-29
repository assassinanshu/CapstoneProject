import pytest
from utils.driver_factory import get_driver
from utils.csv_reader import read_csv
from utils.config_reader import read_config

# ✅ Pytest fixture to initialize and quit the WebDriver for multiple browsers
@pytest.fixture(params=[b['browser'] for b in read_csv("data/browsers.csv")])
def setup(request):
    """
    Fixture to set up and tear down the WebDriver.
    Runs tests for each browser listed in data/browsers.csv.
    """
    # Create a WebDriver instance based on the current browser parameter
    driver = get_driver(request.param)

    # Maximize browser window for better visibility
    driver.maximize_window()

    # Navigate to the application URL defined in config.yaml
    driver.get(read_config()['url'])

    # Provide the driver instance to the test
    yield driver

    # Quit the driver after test execution to close the browser
    driver.quit()
