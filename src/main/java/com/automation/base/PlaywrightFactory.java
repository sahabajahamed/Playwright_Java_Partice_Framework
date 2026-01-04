package com.automation.base;

import com.automation.config.ConfigReader;
import com.microsoft.playwright.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

/**
 * Playwright Factory class for browser initialization
 * Implements Factory pattern and ThreadLocal for thread-safe execution
 */
public class PlaywrightFactory {
    private static final Logger logger = LogManager.getLogger(PlaywrightFactory.class);
    private static final ThreadLocal<Playwright> playwrightThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> browserContextThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThreadLocal = new ThreadLocal<>();

    /**
     * Initialize Playwright instance
     *
     * @return Playwright instance
     */
    public static Playwright getPlaywright() {
        if (playwrightThreadLocal.get() == null) {
            playwrightThreadLocal.set(Playwright.create());
            logger.debug("Playwright instance created for thread: {}", Thread.currentThread().getId());
        }
        return playwrightThreadLocal.get();
    }

    /**
     * Initialize Browser based on configuration
     *
     * @return Browser instance
     */
    public static Browser getBrowser() {
        if (browserThreadLocal.get() == null) {
            Playwright playwright = getPlaywright();
            BrowserType browserType = getBrowserType(playwright);
            BrowserType.LaunchOptions launchOptions = getLaunchOptions();
            browserThreadLocal.set(browserType.launch(launchOptions));
            logger.info("Browser launched: {} (Headless: {})", ConfigReader.getBrowser(), ConfigReader.isHeadless());
        }
        return browserThreadLocal.get();
    }

    /**
     * Get Browser Type based on configuration
     *
     * @param playwright Playwright instance
     * @return BrowserType
     */
    private static BrowserType getBrowserType(Playwright playwright) {
        String browserName = ConfigReader.getBrowser().toLowerCase();
        return switch (browserName) {
            case "firefox" -> playwright.firefox();
            case "webkit" -> playwright.webkit();
            case "chromium", "chrome" -> playwright.chromium();
            default -> {
                logger.warn("Unknown browser type: {}. Defaulting to Chromium", browserName);
                yield playwright.chromium();
            }
        };
    }

    /**
     * Get Browser Launch Options
     *
     * @return LaunchOptions
     */
    private static BrowserType.LaunchOptions getLaunchOptions() {
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions();
        options.setHeadless(ConfigReader.isHeadless());
        options.setSlowMo(ConfigReader.getSlowMo());
        options.setArgs(java.util.List.of("--disable-blink-features=AutomationControlled"));
        return options;
    }

    /**
     * Initialize Browser Context
     *
     * @param deviceName Device name for emulation (optional)
     * @return BrowserContext
     */
    public static BrowserContext getBrowserContext(String deviceName) {
        Browser browser = getBrowser();
        BrowserContext context;
        Browser.NewContextOptions contextOptions;

        if (deviceName != null && !deviceName.isEmpty() && !deviceName.equalsIgnoreCase("desktop")) {
            // Use device emulation based on DeviceConfig
            contextOptions = getDeviceContextOptions(deviceName);
            logger.info("Browser context created with device emulation: {}", deviceName);
        } else {
            // Use default desktop context
            contextOptions = getDefaultContextOptions();
            logger.info("Browser context created for desktop");
        }

        // Enable video recording on failure (must be set during context creation)
        if (ConfigReader.isVideoOnFailure()) {
            contextOptions.setRecordVideoDir(Paths.get(ConfigReader.getVideoPath()));
            contextOptions.setRecordVideoSize(1920, 1080);
        }

        context = browser.newContext(contextOptions);

        // Set timeouts
        context.setDefaultTimeout(ConfigReader.getTimeout());
        context.setDefaultNavigationTimeout(ConfigReader.getNavigationTimeout());

        browserContextThreadLocal.set(context);
        return context;
    }

    /**
     * Get default context options
     *
     * @return Browser.NewContextOptions
     */
    private static Browser.NewContextOptions getDefaultContextOptions() {
        return new Browser.NewContextOptions()
                .setViewportSize(1920, 1080)
                .setLocale("en-US")
                .setTimezoneId("America/New_York");
    }

    /**
     * Get device context options based on device name
     * Falls back to DeviceConfig for device information
     *
     * @param deviceName Device name
     * @return Browser.NewContextOptions
     */
    private static Browser.NewContextOptions getDeviceContextOptions(String deviceName) {
        com.automation.utils.DeviceConfig.DeviceInfo deviceInfo = 
                com.automation.utils.DeviceConfig.getDeviceInfo(deviceName);
        
        if (deviceInfo != null) {
            Browser.NewContextOptions options = new Browser.NewContextOptions()
                    .setViewportSize(deviceInfo.getWidth(), deviceInfo.getHeight())
                    .setLocale("en-US")
                    .setTimezoneId("America/New_York");
            
            // Set mobile/tablet specific options
            if (com.automation.utils.DeviceConfig.isMobile(deviceName)) {
                options.setIsMobile(true)
                       .setHasTouch(true);
            } else if (com.automation.utils.DeviceConfig.isTablet(deviceName)) {
                options.setIsMobile(false)
                       .setHasTouch(true);
            }
            
            return options;
        } else {
            // Unknown device, use default
            return getDefaultContextOptions();
        }
    }

    /**
     * Initialize Page
     *
     * @param deviceName Device name for emulation (optional)
     * @return Page instance
     */
    public static Page getPage(String deviceName) {
        if (pageThreadLocal.get() == null) {
            BrowserContext context = getBrowserContext(deviceName);
            pageThreadLocal.set(context.newPage());
            logger.info("New page created");
        }
        return pageThreadLocal.get();
    }

    /**
     * Get current Page instance
     *
     * @return Page instance
     */
    public static Page getPage() {
        return getPage(null);
    }

    /**
     * Close browser and cleanup ThreadLocal
     */
    public static void closeBrowser() {
        try {
            Page page = pageThreadLocal.get();
            if (page != null) {
                page.close();
                pageThreadLocal.remove();
                logger.debug("Page closed");
            }

            BrowserContext context = browserContextThreadLocal.get();
            if (context != null) {
                context.close();
                browserContextThreadLocal.remove();
                logger.debug("Browser context closed");
            }

            Browser browser = browserThreadLocal.get();
            if (browser != null) {
                browser.close();
                browserThreadLocal.remove();
                logger.info("Browser closed");
            }

            Playwright playwright = playwrightThreadLocal.get();
            if (playwright != null) {
                playwright.close();
                playwrightThreadLocal.remove();
                logger.debug("Playwright instance closed");
            }
        } catch (Exception e) {
            logger.error("Error closing browser: {}", e.getMessage());
        }
    }

    /**
     * Get current browser context
     *
     * @return BrowserContext
     */
    public static BrowserContext getBrowserContext() {
        return browserContextThreadLocal.get();
    }
}

