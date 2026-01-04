package com.automation.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration Reader utility class
 * Reads configuration from properties file
 */
public class ConfigReader {
    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "config.properties";

    static {
        loadProperties();
    }

    /**
     * Load properties from config file
     */
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream inputStream = ConfigReader.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE_PATH)) {
            if (inputStream == null) {
                logger.error("Configuration file '{}' not found in classpath", CONFIG_FILE_PATH);
                throw new RuntimeException("Configuration file not found: " + CONFIG_FILE_PATH);
            }
            properties.load(inputStream);
            logger.info("Configuration file loaded successfully");
        } catch (IOException e) {
            logger.error("Error loading configuration file: {}", e.getMessage());
            throw new RuntimeException("Failed to load configuration file", e);
        }
    }

    /**
     * Get property value by key
     *
     * @param key property key
     * @return property value
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property '{}' not found in configuration", key);
        }
        return value;
    }

    /**
     * Get property value with default value
     *
     * @param key          property key
     * @param defaultValue default value if key not found
     * @return property value or default value
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Get integer property value
     *
     * @param key property key
     * @return integer value
     */
    public static int getIntProperty(String key) {
        String value = getProperty(key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            logger.error("Error parsing integer property '{}': {}", key, e.getMessage());
            return 0;
        }
    }

    /**
     * Get boolean property value
     *
     * @param key property key
     * @return boolean value
     */
    public static boolean getBooleanProperty(String key) {
        String value = getProperty(key);
        return Boolean.parseBoolean(value);
    }

    // Configuration getters
    public static String getBaseUrl() {
        return getProperty("base.url");
    }

    public static String getBrowser() {
        return getProperty("browser", "chromium");
    }

    public static boolean isHeadless() {
        return getBooleanProperty("headless");
    }

    public static int getSlowMo() {
        return getIntProperty("slow.mo");
    }

    public static int getTimeout() {
        return getIntProperty("timeout");
    }

    public static int getNavigationTimeout() {
        return getIntProperty("navigation.timeout");
    }

    public static boolean isScreenshotOnFailure() {
        return getBooleanProperty("screenshot.on.failure");
    }

    public static String getScreenshotPath() {
        return getProperty("screenshot.path", "target/screenshots");
    }

    public static boolean isVideoOnFailure() {
        return getBooleanProperty("video.on.failure");
    }

    public static String getVideoPath() {
        return getProperty("video.path", "target/videos");
    }

    public static int getRetryCount() {
        return getIntProperty("retry.count");
    }

    public static int getThreadCount() {
        return getIntProperty("thread.count");
    }

    public static String getEnvironment() {
        return getProperty("environment", "qa");
    }

    public static String getDefaultDevice() {
        return getProperty("default.device", "desktop");
    }
}

