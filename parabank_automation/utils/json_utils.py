import json, os

def save_user(user, path="data/registered_users.json"):
    """
    Saves user data to a JSON file.

    Args:
        user (dict): User data to be saved.
        path (str): Path where the JSON file will be stored.
    """
    # Ensure the directory exists before saving
    os.makedirs(os.path.dirname(path), exist_ok=True)

    # Write user data to the specified JSON file with indentation for readability
    with open(path, "w") as f:
        json.dump(user, f, indent=4)


def load_user(path="data/registered_users.json"):
    """
    Loads user data from a JSON file.

    Args:
        path (str): Path to the JSON file.

    Returns:
        dict: The user data read from the JSON file.
    """
    # Read and return the contents of the specified JSON file
    with open(path) as f:
        return json.load(f)
