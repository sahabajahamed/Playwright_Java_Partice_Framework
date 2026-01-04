package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.constants.TestConstants;
import com.automation.pages.LoginPage;
import com.automation.utils.ScreenshotUtils;
import com.microsoft.playwright.Page;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

/**
 * Simple Cross-Device Test
 * Opens the login page and verifies elements are visible across all devices
 */
@Epic("Responsive Design")
@Feature("Cross-Device Visibility")
public class SimpleCrossDeviceTest extends BaseTest {

    /**
     * DataProvider for all devices
     */
    @DataProvider(name = "allDevices")
    public Object[][] getAllDevices() {
        return new Object[][]{
                {TestConstants.DEVICE_DESKTOP, "Desktop"},
                {TestConstants.DEVICE_IPAD_PRO, "Tablet"},
                {TestConstants.DEVICE_IPHONE_14, "Mobile"},
                {TestConstants.DEVICE_PIXEL_7, "Mobile"}
        };
    }

    /**
     * Simple test: Open URL and verify elements are visible on all devices
     */
    @Test(dataProvider = "allDevices", priority = 1,
          description = "Open login page and verify elements are visible across all devices",
          groups = {TestConstants.TAG_RESPONSIVE})
    @Description("Opens the login page URL and verifies that all UI elements are visible and accessible on Desktop, Tablet, and Mobile devices")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Cross-Device Visibility Check")
    public void testLoginPageVisibilityAcrossDevices(String deviceName, String deviceType) {
        // Get page with specific device emulation
        this.deviceName = deviceName;
        Page page = getPageWithDevice(deviceName);
        
        LoginPage loginPage = new LoginPage(page);
        
        // Step 1: Navigate to login page
        Allure.step("Navigate to login page on " + deviceName, () -> {
            loginPage.navigateToLoginPage();
            page.waitForLoadState();
        });
        
        // Step 2: Get viewport information
        int viewportWidth = page.viewportSize().width;
        int viewportHeight = page.viewportSize().height;
        
        // Add device information to Allure report
        String deviceInfo = String.format(
            "Device: %s\nType: %s\nViewport: %dx%d\nURL: %s",
            deviceName, deviceType, viewportWidth, viewportHeight,
            page.url()
        );
        Allure.addAttachment("Device Information", deviceInfo);
        
        // Step 3: Verify username field is visible
        Allure.step("Verify username field is visible on " + deviceName, () -> {
            boolean isUsernameVisible = loginPage.isUsernameFieldVisible();
            Assert.assertTrue(isUsernameVisible, 
                String.format("Username field should be visible on %s (%s)", deviceName, deviceType));
        });
        
        // Step 4: Verify password field is visible
        Allure.step("Verify password field is visible on " + deviceName, () -> {
            boolean isPasswordVisible = loginPage.isPasswordFieldVisible();
            Assert.assertTrue(isPasswordVisible, 
                String.format("Password field should be visible on %s (%s)", deviceName, deviceType));
        });
        
        // Step 5: Verify login button is visible
        Allure.step("Verify login button is visible on " + deviceName, () -> {
            boolean isLoginButtonVisible = loginPage.isLoginButtonVisible();
            Assert.assertTrue(isLoginButtonVisible, 
                String.format("Login button should be visible on %s (%s)", deviceName, deviceType));
        });
        
        // Step 6: Verify page title
        Allure.step("Verify page title on " + deviceName, () -> {
            String pageTitle = page.title();
            Assert.assertNotNull(pageTitle, "Page title should not be null on " + deviceName);
            Assert.assertFalse(pageTitle.isEmpty(), "Page title should not be empty on " + deviceName);
            Allure.addAttachment("Page Title", pageTitle);
        });
        
        // Step 7: Verify current URL
        Allure.step("Verify current URL on " + deviceName, () -> {
            String currentUrl = page.url();
            Assert.assertNotNull(currentUrl, "Current URL should not be null");
            Assert.assertTrue(currentUrl.contains("login"), 
                "URL should contain 'login', got: " + currentUrl);
            Allure.addAttachment("Current URL", currentUrl);
        });
        
        // Step 8: Capture screenshot for this device
        Allure.step("Capture screenshot for " + deviceName, () -> {
            ScreenshotUtils.captureScreenshot(page, "login_page_" + deviceType.toLowerCase(), deviceName);
        });
        
        // Step 9: Display viewport information
        System.out.println("========================================");
        System.out.println("Device: " + deviceName + " (" + deviceType + ")");
        System.out.println("Viewport: " + viewportWidth + "x" + viewportHeight);
        System.out.println("URL: " + page.url());
        System.out.println("Page Title: " + page.title());
        System.out.println("Username Field Visible: " + loginPage.isUsernameFieldVisible());
        System.out.println("Password Field Visible: " + loginPage.isPasswordFieldVisible());
        System.out.println("Login Button Visible: " + loginPage.isLoginButtonVisible());
        System.out.println("========================================");
    }
}

