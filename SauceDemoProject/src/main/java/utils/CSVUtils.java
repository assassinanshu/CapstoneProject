package utils;

import java.io.*;
import java.util.*;

public class CSVUtils {

    // Method to read a CSV file and return the data as a list of maps (key = column name, value = cell value)
    public static List<Map<String, String>> readCSV(String filePath) {

        // Create an empty list to hold all rows from the CSV
        List<Map<String, String>> data = new ArrayList<>();

        try {
            // Create a File object using the provided file path
            File file = new File(filePath);

            // Check if the file exists before reading
            if (!file.exists()) {
                System.out.println("❌ CSV File not found at: " + file.getAbsolutePath());
                return data; // Return empty list if file missing
            }

            // Initialize BufferedReader to read the file line by line
            BufferedReader br = new BufferedReader(new FileReader(file));

            // Read the first line to get column headers
            String[] headers = br.readLine().split(",");
            String line;

            // Read remaining lines (each representing one row of data)
            while ((line = br.readLine()) != null) {

                // Split each line into individual values based on commas
                String[] values = line.split(",");

                // Create a map to store column-value pairs for this row
                Map<String, String> map = new HashMap<>();

                // Loop through headers and values to populate the map
                for (int i = 0; i < headers.length && i < values.length; i++) {
                    map.put(headers[i].trim(), values[i].trim());
                }

                // Add the populated map (row) to the list
                data.add(map);
            }

            // Close the reader after file processing is complete
            br.close();

        } catch (Exception e) {
            // Print stack trace if any exception occurs during file reading
            e.printStackTrace();
        }

        // Return the complete list of row maps
        return data;
    }
}
