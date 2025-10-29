package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    // 🔹 Properties object to hold configuration key-value pairs
    private Properties prop;

    // -----------------------------------------------------------------
    // 📘 Constructor: Loads properties file from the given file path
    // -----------------------------------------------------------------
    public ConfigReader(String filePath) throws IOException {
        prop = new Properties(); // Initialize Properties object

        // Create a file input stream to read from the configuration file
        FileInputStream fis = new FileInputStream(filePath);

        // Load key-value pairs from the file into the Properties object
        prop.load(fis);
    }

    // -----------------------------------------------------------------
    // 🔍 Method to fetch a property value by its key
    // -----------------------------------------------------------------
    public String getProperty(String key) {
        // Returns the value for the provided key, or null if not found
        return prop.getProperty(key);
    }
}
