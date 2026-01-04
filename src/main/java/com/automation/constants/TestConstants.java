package com.automation.constants;

/**
 * Test Constants class
 * Contains all test-related constants
 */
public class TestConstants {
    // Timeouts
    public static final int DEFAULT_TIMEOUT = 30000;
    public static final int SHORT_TIMEOUT = 5000;
    public static final int LONG_TIMEOUT = 60000;

    // Test Data
    public static final String TEST_USERNAME = "walker@yopmail.com";
    public static final String TEST_PASSWORD = "Password@800";
    public static final String INVALID_USERNAME = "invalid@email.com";
    public static final String INVALID_PASSWORD = "invalid_pass";

    // URLs
    public static final String LOGIN_PAGE_URL = "/login";
    public static final String DYNAMIC_CONTENT_URL = "/dynamic_content";
    public static final String DYNAMIC_LOADING_URL = "/dynamic_loading/1";

    // Device Names
    public static final String DEVICE_IPHONE_14 = "iPhone 14";
    public static final String DEVICE_PIXEL_7 = "Pixel 7";
    public static final String DEVICE_IPAD_PRO = "iPad Pro";
    public static final String DEVICE_DESKTOP = "desktop";

    // Test Tags
    public static final String TAG_SMOKE = "smoke";
    public static final String TAG_REGRESSION = "regression";
    public static final String TAG_RESPONSIVE = "responsive";
    public static final String TAG_SANITY = "sanity";

    private TestConstants() {
        // Private constructor to prevent instantiation
    }
}

