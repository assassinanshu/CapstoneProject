import csv

def read_csv(path):
    """
    Reads data from a CSV file and returns it as a list of dictionaries.
    Each dictionary represents a row, with column headers as keys.

    Args:
        path (str): The file path to the CSV file.

    Returns:
        list[dict]: A list containing each row's data as a dictionary.
    """
    # Open the specified CSV file
    with open(path) as f:
        # Read the CSV file as a list of dictionaries and return it
        return list(csv.DictReader(f))
