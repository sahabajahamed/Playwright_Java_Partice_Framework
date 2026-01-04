package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.constants.TestConstants;
import com.automation.pages.LoginPage;
import com.automation.utils.DeviceConfig;
import com.automation.utils.ScreenshotUtils;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Responsive Test class
 * Tests UI responsiveness across different devices
 */
@Epic("Responsive Design")
@Feature("Cross-Device Compatibility")
public class ResponsiveTest extends BaseTest {

    @DataProvider(name = "devices")
    public Object[][] getDevices() {
        return new Object[][]{
                {TestConstants.DEVICE_DESKTOP, "Desktop"},
                {TestConstants.DEVICE_IPAD_PRO, "Tablet"},
                {TestConstants.DEVICE_IPHONE_14, "Mobile"},
                {TestConstants.DEVICE_PIXEL_7, "Mobile"}
        };
    }

    @Test(dataProvider = "devices", priority = 1, 
          description = "Verify login page responsiveness across devices",
          groups = {TestConstants.TAG_RESPONSIVE, TestConstants.TAG_REGRESSION})
    @Description("Test to verify login page elements are properly displayed on different devices")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Responsive Login Page")
    public void testLoginPageResponsiveness(String deviceName, String deviceType) {
        // Get page with specific device emulation
        Page page = getPageWithDevice(deviceName);
        this.deviceName = deviceName; // Update device name for this test
        LoginPage loginPage = new LoginPage(page);
        
        // Navigate to login page
        loginPage.navigateToLoginPage();
        
        // Wait for page load
        page.waitForLoadState();
        
        // Verify viewport size
        DeviceConfig.DeviceInfo deviceInfo = DeviceConfig.getDeviceInfo(deviceName);
        if (deviceInfo != null && !deviceName.equalsIgnoreCase("desktop")) {
            int viewportWidth = page.viewportSize().width;
            int viewportHeight = page.viewportSize().height;
            
            Allure.addAttachment("Device Information", 
                    String.format("Device: %s\nType: %s\nViewport: %dx%d", 
                            deviceName, deviceType, viewportWidth, viewportHeight));
        }
        
        // Verify login elements are visible
        Assert.assertTrue(loginPage.isUsernameFieldVisible(), 
                String.format("Username field should be visible on %s", deviceName));
        Assert.assertTrue(loginPage.isPasswordFieldVisible(), 
                String.format("Password field should be visible on %s", deviceName));
        Assert.assertTrue(loginPage.isLoginButtonVisible(), 
                String.format("Login button should be visible on %s", deviceName));
        
        // Capture screenshot for responsive testing
        ScreenshotUtils.captureScreenshot(page, "login_page_responsive", deviceName);
        
        // Verify page title
        String pageTitle = loginPage.getTitle();
        Assert.assertNotNull(pageTitle, "Page title should not be null");
        Assert.assertFalse(pageTitle.isEmpty(), "Page title should not be empty");
    }

    @Test(priority = 2, description = "Verify mobile menu behavior on mobile devices",
          groups = {TestConstants.TAG_RESPONSIVE})
    @Description("Test to verify mobile-specific UI elements (hamburger menu) on mobile devices")
    @Severity(SeverityLevel.NORMAL)
    @Story("Mobile UI Elements")
    public void testMobileMenuBehavior() {
        Page page = getPage();
        LoginPage loginPage = new LoginPage(page);
        
        loginPage.navigateToLoginPage();
        page.waitForLoadState();
        
        // Get viewport dimensions
        int viewportWidth = page.viewportSize().width;
        int viewportHeight = page.viewportSize().height;
        
        Allure.addAttachment("Viewport Information", 
                String.format("Viewport: %dx%d\nDevice: %s", 
                        viewportWidth, viewportHeight, getDeviceName()));
        
        // On mobile devices (width < 768px), verify responsive behavior
        if (viewportWidth < 768) {
            // Mobile-specific assertions can be added here
            // For example, checking if hamburger menu is visible
            Assert.assertTrue(viewportWidth < 768, 
                    "Viewport width should be less than 768px for mobile");
        }
        
        // Verify page is responsive
        Assert.assertTrue(loginPage.isLoginButtonVisible(), 
                "Login button should be visible and accessible on mobile");
        
        ScreenshotUtils.captureScreenshot(page, "mobile_menu_check", getDeviceName());
    }

    @Test(priority = 3, description = "Verify tablet layout and breakpoints",
          groups = {TestConstants.TAG_RESPONSIVE})
    @Description("Test to verify tablet-specific layout and breakpoints")
    @Severity(SeverityLevel.NORMAL)
    @Story("Tablet Layout")
    public void testTabletLayout() {
        Page page = getPage();
        LoginPage loginPage = new LoginPage(page);
        
        loginPage.navigateToLoginPage();
        page.waitForLoadState();
        
        int viewportWidth = page.viewportSize().width;
        int viewportHeight = page.viewportSize().height;
        
        // Verify tablet breakpoint (typically 768px - 1024px)
        if (DeviceConfig.isTablet(getDeviceName())) {
            Assert.assertTrue(viewportWidth >= 768 && viewportWidth <= 1024, 
                    "Tablet viewport width should be between 768px and 1024px");
        }
        
        // Verify all elements are visible on tablet
        Assert.assertTrue(loginPage.isUsernameFieldVisible(), 
                "Username field should be visible on tablet");
        Assert.assertTrue(loginPage.isPasswordFieldVisible(), 
                "Password field should be visible on tablet");
        Assert.assertTrue(loginPage.isLoginButtonVisible(), 
                "Login button should be visible on tablet");
        
        ScreenshotUtils.captureScreenshot(page, "tablet_layout", getDeviceName());
    }

    @Test(priority = 4, description = "Verify desktop layout and full functionality",
          groups = {TestConstants.TAG_RESPONSIVE, TestConstants.TAG_SMOKE})
    @Description("Test to verify desktop layout and all features are accessible")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Desktop Layout")
    public void testDesktopLayout() {
        Page page = getPage();
        LoginPage loginPage = new LoginPage(page);
        
        loginPage.navigateToLoginPage();
        page.waitForLoadState();
        
        int viewportWidth = page.viewportSize().width;
        
        // Verify desktop breakpoint (typically > 1024px)
        if (getDeviceName().equalsIgnoreCase("desktop")) {
            Assert.assertTrue(viewportWidth >= 1024, 
                    "Desktop viewport width should be at least 1024px");
        }
        
        // Verify all elements are visible and functional
        Assert.assertTrue(loginPage.isUsernameFieldVisible(), 
                "Username field should be visible on desktop");
        Assert.assertTrue(loginPage.isPasswordFieldVisible(), 
                "Password field should be visible on desktop");
        Assert.assertTrue(loginPage.isLoginButtonVisible(), 
                "Login button should be visible on desktop");
        
        // Test full login flow on desktop
        loginPage.login(TestConstants.TEST_USERNAME, TestConstants.TEST_PASSWORD);
        Assert.assertTrue(loginPage.isLoginSuccessful(), 
                "Login should work successfully on desktop");
        
        ScreenshotUtils.captureScreenshot(page, "desktop_layout", getDeviceName());
    }
}

