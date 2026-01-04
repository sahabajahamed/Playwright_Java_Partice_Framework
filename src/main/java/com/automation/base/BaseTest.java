package com.automation.base;

import java.io.ByteArrayInputStream;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.automation.config.ConfigReader;
import com.automation.utils.ScreenshotUtils;
import com.microsoft.playwright.Page;

import io.qameta.allure.Allure;

/**
 * Base Test class
 * All test classes should extend this class
 */
public class BaseTest {
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected Page page;
    protected String deviceName;

    /**
     * Setup method - runs before each test method
     *
     * @param device Device name for responsive testing (optional)
     */
    @BeforeMethod(alwaysRun = true)
    @Parameters({"device"})
    public void setUp(@Optional String device) {
        deviceName = device != null ? device : ConfigReader.getDefaultDevice();
        logger.info("Setting up test with device: {}", deviceName);
        page = PlaywrightFactory.getPage(deviceName);
        // Only set default viewport if device is desktop
        if (deviceName == null || deviceName.equalsIgnoreCase("desktop")) {
            page.setViewportSize(1920, 1080); // Default viewport for desktop
        }
    }

    /**
     * Tear down method - runs after each test method
     *
     * @param result Test result
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            logger.error("Test '{}' failed. Capturing screenshot and video.", result.getMethod().getMethodName());
            
            // Capture screenshot on failure
            if (ConfigReader.isScreenshotOnFailure()) {
                String screenshotPath = ScreenshotUtils.captureScreenshot(page, result.getMethod().getMethodName());
                if (screenshotPath != null) {
                    try {
                        byte[] screenshotBytes = java.nio.file.Files.readAllBytes(
                                java.nio.file.Paths.get(screenshotPath));
                        Allure.addAttachment("Screenshot on Failure", 
                                "image/png", 
                                new ByteArrayInputStream(screenshotBytes),
                                ".png");
                    } catch (Exception e) {
                        logger.error("Error attaching screenshot to Allure: {}", e.getMessage());
                    }
                }
            }

            // Attach page source to Allure
            try {
                String pageSource = page.content();
                Allure.addAttachment("Page Source", "text/html", pageSource);
            } catch (Exception e) {
                logger.error("Error attaching page source to Allure: {}", e.getMessage());
            }
        }

        // Close browser after test
        PlaywrightFactory.closeBrowser();
        logger.info("Test teardown completed");
    }

    /**
     * Suite setup - runs once before all tests
     */
    @BeforeSuite(alwaysRun = true)
    public void suiteSetup() {
        logger.info("========== Test Suite Started ==========");
        logger.info("Environment: {}", ConfigReader.getEnvironment());
        logger.info("Base URL: {}", ConfigReader.getBaseUrl());
        logger.info("Browser: {}", ConfigReader.getBrowser());
        logger.info("Headless Mode: {}", ConfigReader.isHeadless());
    }

    /**
     * Suite teardown - runs once after all tests
     */
    @AfterSuite(alwaysRun = true)
    public void suiteTeardown() {
        logger.info("========== Test Suite Completed ==========");
    }

    /**
     * Get current page instance
     *
     * @return Page instance
     */
    protected Page getPage() {
        return page;
    }

    /**
     * Get current device name
     *
     * @return Device name
     */
    protected String getDeviceName() {
        return deviceName;
    }

    /**
     * Get page with specific device emulation
     * Useful for responsive testing with DataProvider
     *
     * @param device Device name
     * @return Page instance with device emulation
     */
    protected Page getPageWithDevice(String device) {
        // Close existing browser if exists
        PlaywrightFactory.closeBrowser();
        // Create new page with device emulation and store it
        page = PlaywrightFactory.getPage(device);
        return page;
    }
}

