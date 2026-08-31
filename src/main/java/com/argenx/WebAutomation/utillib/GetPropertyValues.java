package com.argenx.WebAutomation.utillib;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.argenx.WebAutomation.base.BaseLib;
import com.argenx.WebAutomation.seleniumUtils.FrameworkException;

public class GetPropertyValues {

    private static Properties genericProperties = new Properties();
    private static Properties environmentProperties = new Properties();
    private static Logger logger = Logger.getLogger(GetPropertyValues.class.getName());

    /**
     * Default constructor: Reads configuration properties from default locations.
     *
     * @throws FrameworkException if properties cannot be loaded
     */
    public GetPropertyValues() throws FrameworkException {
        this(null, null);
    }

    /**
     * Constructor to read properties from specified file paths.
     *
     * @param genericPropertiesFile    Path to the generic properties file
     * @param environmentPropertiesFile Path to the environment-specific properties file
     * @throws FrameworkException if properties cannot be loaded
     */
    public GetPropertyValues(String genericPropertiesFile, String environmentPropertiesFile) throws FrameworkException {
        loadGenericProperties(genericPropertiesFile);
        loadEnvironmentProperties(environmentPropertiesFile);
    }

    /**
     * Load generic properties from the specified file or default location.
     *
     * @param genericPropertiesFile Path to the generic properties file
     * @throws FrameworkException if properties cannot be loaded
     */
    private void loadGenericProperties(String genericPropertiesFile) throws FrameworkException {
        try (InputStream inputStream = getInputStream(
                genericPropertiesFile, "./src/main/java/com/argenx/WebAutomation/properties/generic.properties",
                "generic.properties")) {
            if (inputStream != null) {
                genericProperties.load(inputStream);
                logger.info("Loaded generic properties successfully.");
            } else {
                throw new FrameworkException("Generic properties file not found.");
            }
        } catch (IOException e) {
            throw new FrameworkException("Failed to load generic properties.", e);
        }
    }

    /**
     * Load environment-specific properties from the specified file or default location.
     *
     * @param environmentPropertiesFile Path to the environment properties file
     * @throws FrameworkException if properties cannot be loaded
     */
    private void loadEnvironmentProperties(String environmentPropertiesFile) throws FrameworkException {
        String envConfigFile = BaseLib.globalEnvironment.toLowerCase() + "_config.properties";
        try (InputStream inputStream = getInputStream(
                environmentPropertiesFile, "./" + envConfigFile, envConfigFile)) {
            if (inputStream != null) {
                environmentProperties.load(inputStream);
                logger.info("Loaded environment properties successfully.");
            } else {
                throw new FrameworkException("Environment properties file not found.");
            }
        } catch (IOException e) {
            throw new FrameworkException("Failed to load environment properties.", e);
        }
    }

    /**
     * Get an InputStream for the specified file or resource.
     *
     * @param specifiedFile Path to the specified file
     * @param defaultFile   Default file path
     * @param resourceFile  Resource file name
     * @return InputStream if the file or resource is found, null otherwise
     */
    private InputStream getInputStream(String specifiedFile, String defaultFile, String resourceFile) {
        try {
            if (specifiedFile != null) {
                File file = new File(specifiedFile);
                if (file.exists()) {
                    return new FileInputStream(file);
                }
            } else {
                File defaultFileObj = new File(defaultFile);
                if (defaultFileObj.exists()) {
                    return new FileInputStream(defaultFileObj);
                } else {
                    return getClass().getClassLoader().getResourceAsStream(resourceFile);
                }
            }
        } catch (IOException e) {
            logger.log(Level.WARNING, "Unable to get InputStream for file: " + specifiedFile, e);
        }
        return null;
    }

    /**
     * Retrieve the value of a property from the generic properties file.
     *
     * @param propertyName Name of the property
     * @return Property value
     * @throws FrameworkException if the property is not found
     */
    public static String getGenericProperty(String propertyName) throws FrameworkException {
        String value = genericProperties.getProperty(propertyName);
        if (value != null) {
            return value;
        } else {
            throw new FrameworkException("Generic property not found: " + propertyName);
        }
    }

    /**
     * Retrieve the value of a property from the environment properties file.
     *
     * @param propertyName Name of the property
     * @return Property value
     * @throws FrameworkException if the property is not found
     */
    public static String getEnvironmentProperty(String propertyName) throws FrameworkException {
        String value = environmentProperties.getProperty(propertyName);
        if (value != null) {
            return value;
        } else {
            throw new FrameworkException("Environment property not found: " + propertyName);
        }
    }

    /**
     * Retrieve a property value from a specified file.
     *
     * @param file File path
     * @param key  Property key
     * @return Property value
     */
    public static String getPropertyValues(String file, String key) {
        try (InputStream inputStream = new FileInputStream(new File(file))) {
            Properties prop = new Properties();
            prop.load(inputStream);
            return prop.getProperty(key);
        } catch (IOException e) {
            logger.log(Level.WARNING, "Failed to load property: " + key + " from file: " + file, e);
        }
        return null;
    }
}
