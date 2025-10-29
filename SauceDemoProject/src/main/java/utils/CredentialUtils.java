package utils;

import java.util.List;
import java.util.Map;

public class CredentialUtils {

    // Method to fetch password for a given username from the CSV file
    public static String getPasswordForUser(String username) {

        // Read all credentials from the CSV file as a list of key-value pairs
        List<Map<String, String>> credentials = CSVUtils.readCSV("resources/testdata/credentials.csv");

        // Loop through each record (row) in the CSV
        for (Map<String, String> row : credentials) {

            // Compare the username column (case-insensitive) with the given username
            if (row.get("Username").equalsIgnoreCase(username)) {

                // If match found, return the corresponding password
                return row.get("Password");
            }
        }

        // If no matching username is found, throw an exception
        throw new RuntimeException("No password found for username: " + username);
    }
}
