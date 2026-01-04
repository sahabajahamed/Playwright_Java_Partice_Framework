package com.automation.utils;

import com.automation.config.ConfigReader;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Screenshot utility class
 * Handles screenshot capture and storage
 */
public class ScreenshotUtils {
    private static final Logger logger = LogManager.getLogger(ScreenshotUtils.class);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    /**
     * Capture screenshot
     *
     * @param page     Playwright Page instance
     * @param testName Test name
     * @return Screenshot file path
     */
    public static String captureScreenshot(Page page, String testName) {
        try {
            String screenshotDir = ConfigReader.getScreenshotPath();
            createDirectoryIfNotExists(screenshotDir);

            String timestamp = LocalDateTime.now().format(formatter);
            String fileName = String.format("%s_%s.png", testName, timestamp);
            String filePath = screenshotDir + "/" + fileName;

            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(filePath))
                    .setFullPage(true));

            logger.info("Screenshot captured: {}", filePath);
            return filePath;
        } catch (Exception e) {
            logger.error("Error capturing screenshot: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Capture screenshot with custom name
     *
     * @param page     Playwright Page instance
     * @param fileName Custom file name
     * @return Screenshot file path
     */
    public static String captureScreenshot(Page page, String fileName, String deviceName) {
        try {
            String screenshotDir = ConfigReader.getScreenshotPath() + "/" + deviceName;
            createDirectoryIfNotExists(screenshotDir);

            String timestamp = LocalDateTime.now().format(formatter);
            String fullFileName = String.format("%s_%s_%s.png", fileName, deviceName, timestamp);
            String filePath = screenshotDir + "/" + fullFileName;

            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(filePath))
                    .setFullPage(true));

            logger.info("Screenshot captured: {}", filePath);
            return filePath;
        } catch (Exception e) {
            logger.error("Error capturing screenshot: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Create directory if it doesn't exist
     *
     * @param directoryPath Directory path
     */
    private static void createDirectoryIfNotExists(String directoryPath) {
        try {
            if (!Files.exists(Paths.get(directoryPath))) {
                Files.createDirectories(Paths.get(directoryPath));
                logger.debug("Created directory: {}", directoryPath);
            }
        } catch (Exception e) {
            logger.error("Error creating directory: {}", e.getMessage());
        }
    }
}

