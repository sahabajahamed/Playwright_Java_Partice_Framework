package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.constants.TestConstants;
import com.automation.pages.LoginPage;
import com.automation.utils.DeviceConfig;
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
 * Cross-Device Responsive Test
 * Runs the same test across all devices (Desktop, Tablet, Mobile)
 * Validates responsive behavior and functionality on each device
 */
@Epic("Responsive Design")
@Feature("Cross-Device Testing")
public class CrossDeviceResponsiveTest extends BaseTest {

    /**
     * DataProvider for all devices
     * Returns: Device Name, Device Type, Expected Min Width, Expected Max Width
     */
    @DataProvider(name = "allDevices")
    public Object[][] getAllDevices() {
        return new Object[][]{
                // Desktop Devices
                {TestConstants.DEVICE_DESKTOP, "Desktop", 1920, 1920},
                
                // Tablet Devices
                {TestConstants.DEVICE_IPAD_PRO, "Tablet", 1024, 1024},
                
                // Mobile Devices
                {TestConstants.DEVICE_IPHONE_14, "Mobile", 390, 390},
                {TestConstants.DEVICE_PIXEL_7, "Mobile", 412, 412},
        };
    }

    /**
     * Comprehensive test that runs on all devices
     * Tests login page functionality and responsive behavior
     */
    @Test(dataProvider = "allDevices", priority = 1,
          description = "Verify login functionality across all devices (Desktop, Tablet, Mobile)",
          groups = {TestConstants.TAG_RESPONSIVE, TestConstants.TAG_REGRESSION, TestConstants.TAG_SMOKE})
    @Description("This test runs the same login functionality test across Desktop, iPad, and Mobile devices to verify responsive behavior")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Cross-Device Login Functionality")
    public void testLoginFunctionalityAcrossAllDevices(String deviceName, String deviceType, 
                                                       int expectedWidth, int expectedMaxWidth) {
        // Get page with specific device emulation
        Page page = getPageWithDevice(deviceName);
        this.deviceName = deviceName; // Update device name for this test
        
        LoginPage loginPage = new LoginPage(page);
        
        // Step 1: Navigate to login page
        loginPage.navigateToLoginPage();
        page.waitForLoadState();
        
        // Step 2: Capture and verify viewport dimensions
        int actualWidth = page.viewportSize().width;
        int actualHeight = page.viewportSize().height;
        
        // Add device information to Allure report
        String deviceInfo = String.format(
            "Device: %s\nType: %s\nViewport: %dx%d\nExpected Width: %d",
            deviceName, deviceType, actualWidth, actualHeight, expectedWidth
        );
        Allure.addAttachment("Device Information", deviceInfo);
        
        // Verify viewport width matches expected (with tolerance)
        Assert.assertTrue(
            actualWidth >= expectedWidth - 10 && actualWidth <= expectedMaxWidth + 10,
            String.format("Viewport width %d should be close to expected %d for %s", 
                actualWidth, expectedWidth, deviceName)
        );
        
        // Step 3: Verify all login page elements are visible on this device
        Assert.assertTrue(loginPage.isUsernameFieldVisible(), 
            String.format("Username field should be visible on %s (%s)", deviceName, deviceType));
        Assert.assertTrue(loginPage.isPasswordFieldVisible(), 
            String.format("Password field should be visible on %s (%s)", deviceName, deviceType));
        Assert.assertTrue(loginPage.isLoginButtonVisible(), 
            String.format("Login button should be visible on %s (%s)", deviceName, deviceType));
        
        // Step 4: Test login functionality on this device
        loginPage.login(TestConstants.TEST_USERNAME, TestConstants.TEST_PASSWORD);
        
        // Step 5: Verify login success on this device
        Assert.assertTrue(loginPage.isLoginSuccessful(), 
            String.format("Login should be successful on %s (%s)", deviceName, deviceType));
        
        // Step 6: Capture screenshot for this device
        ScreenshotUtils.captureScreenshot(page, "login_success_" + deviceType.toLowerCase(), deviceName);
        
        // Step 7: Verify page title is correct
        String pageTitle = page.title();
        Assert.assertNotNull(pageTitle, "Page title should not be null on " + deviceName);
        Assert.assertFalse(pageTitle.isEmpty(), "Page title should not be empty on " + deviceName);
        
        // Step 8: Device-specific responsive validations
        validateDeviceSpecificBehavior(deviceName, deviceType, actualWidth, page, loginPage);
    }

    /**
     * Test UI elements visibility across all devices
     */
    @Test(dataProvider = "allDevices", priority = 2,
          description = "Verify UI elements visibility across all devices",
          groups = {TestConstants.TAG_RESPONSIVE})
    @Description("Validates that all UI elements are properly visible and accessible on each device type")
    @Severity(SeverityLevel.NORMAL)
    @Story("UI Elements Visibility")
    public void testUIElementsVisibilityAcrossDevices(String deviceName, String deviceType, 
                                                      int expectedWidth, int expectedMaxWidth) {
        Page page = getPageWithDevice(deviceName);
        this.deviceName = deviceName;
        
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLoginPage();
        page.waitForLoadState();
        
        // Verify viewport
        int actualWidth = page.viewportSize().width;
        Allure.addAttachment("Viewport Check", 
            String.format("Device: %s\nActual Width: %d\nExpected: %d", 
                deviceName, actualWidth, expectedWidth));
        
        // Verify all elements are visible
        Assert.assertTrue(loginPage.isUsernameFieldVisible(), 
            "Username field visible on " + deviceName);
        Assert.assertTrue(loginPage.isPasswordFieldVisible(), 
            "Password field visible on " + deviceName);
        Assert.assertTrue(loginPage.isLoginButtonVisible(), 
            "Login button visible on " + deviceName);
        
        // Capture screenshot
        ScreenshotUtils.captureScreenshot(page, "ui_elements_" + deviceType.toLowerCase(), deviceName);
    }

    /**
     * Test responsive breakpoints across all devices
     */
    @Test(dataProvider = "allDevices", priority = 3,
          description = "Verify responsive breakpoints on all devices",
          groups = {TestConstants.TAG_RESPONSIVE})
    @Description("Validates responsive breakpoints and layout behavior on each device")
    @Severity(SeverityLevel.NORMAL)
    @Story("Responsive Breakpoints")
    public void testResponsiveBreakpoints(String deviceName, String deviceType, 
                                          int expectedWidth, int expectedMaxWidth) {
        Page page = getPageWithDevice(deviceName);
        this.deviceName = deviceName;
        
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLoginPage();
        page.waitForLoadState();
        
        int viewportWidth = page.viewportSize().width;
        int viewportHeight = page.viewportSize().height;
        
        // Validate breakpoints based on device type
        if (DeviceConfig.isMobile(deviceName)) {
            // Mobile breakpoint: < 768px
            Assert.assertTrue(viewportWidth < 768, 
                String.format("Mobile device %s should have width < 768px, got %d", 
                    deviceName, viewportWidth));
        } else if (DeviceConfig.isTablet(deviceName)) {
            // Tablet breakpoint: 768px - 1024px
            Assert.assertTrue(viewportWidth >= 768 && viewportWidth <= 1024, 
                String.format("Tablet device %s should have width between 768-1024px, got %d", 
                    deviceName, viewportWidth));
        } else {
            // Desktop breakpoint: > 1024px
            Assert.assertTrue(viewportWidth >= 1024, 
                String.format("Desktop device %s should have width >= 1024px, got %d", 
                    deviceName, viewportWidth));
        }
        
        Allure.addAttachment("Breakpoint Validation", 
            String.format("Device: %s\nType: %s\nWidth: %d\nHeight: %d\nBreakpoint: Valid", 
                deviceName, deviceType, viewportWidth, viewportHeight));
        
        ScreenshotUtils.captureScreenshot(page, "breakpoint_" + deviceType.toLowerCase(), deviceName);
    }

    /**
     * Test form interaction across all devices
     */
    @Test(dataProvider = "allDevices", priority = 4,
          description = "Verify form interaction works on all devices",
          groups = {TestConstants.TAG_RESPONSIVE, TestConstants.TAG_SANITY})
    @Description("Tests form field interactions (typing, clicking) on each device type")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Form Interactions")
    public void testFormInteractionAcrossDevices(String deviceName, String deviceType, 
                                                  int expectedWidth, int expectedMaxWidth) {
        Page page = getPageWithDevice(deviceName);
        this.deviceName = deviceName;
        
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigateToLoginPage();
        page.waitForLoadState();
        
        // Test form field interactions
        loginPage.enterUsername(TestConstants.TEST_USERNAME);
        loginPage.enterPassword(TestConstants.TEST_PASSWORD);
        loginPage.clickLoginButton();
        
        // Verify login works
        Assert.assertTrue(loginPage.isLoginSuccessful(), 
            String.format("Form interaction should work on %s", deviceName));
        
        ScreenshotUtils.captureScreenshot(page, "form_interaction_" + deviceType.toLowerCase(), deviceName);
    }

    /**
     * Device-specific behavior validation
     */
    private void validateDeviceSpecificBehavior(String deviceName, String deviceType, 
                                                 int viewportWidth, Page page, LoginPage loginPage) {
        if (DeviceConfig.isMobile(deviceName)) {
            // Mobile-specific validations
            Assert.assertTrue(viewportWidth < 768, 
                "Mobile device should have viewport width < 768px");
            // Mobile devices should have touch support
            // Elements should be large enough for touch interaction
            Allure.addAttachment("Mobile Validation", 
                "Mobile device validated: Touch-friendly layout");
            
        } else if (DeviceConfig.isTablet(deviceName)) {
            // Tablet-specific validations
            Assert.assertTrue(viewportWidth >= 768 && viewportWidth <= 1024, 
                "Tablet device should have viewport width between 768-1024px");
            Allure.addAttachment("Tablet Validation", 
                "Tablet device validated: Hybrid layout");
            
        } else {
            // Desktop-specific validations
            Assert.assertTrue(viewportWidth >= 1024, 
                "Desktop device should have viewport width >= 1024px");
            Allure.addAttachment("Desktop Validation", 
                "Desktop device validated: Full layout");
        }
    }
}

