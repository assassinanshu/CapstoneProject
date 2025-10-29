import yaml

def read_config():
    """
    Reads configuration settings from the YAML file located at 'config/config.yaml'.
    Returns:
        A Python dictionary containing all configuration values (e.g., browser, URL, timeouts).
    """
    # Open and read the YAML configuration file
    with open("config/config.yaml") as f:
        # Parse and return the YAML content as a Python dictionary
        return yaml.safe_load(f)
