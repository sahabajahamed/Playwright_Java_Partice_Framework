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
 * Login Cross-Device Test
 * Performs actual login on all devices and verifies success
 */
@Epic("Authentication")
@Feature("Cross-Device Login")
public class LoginCrossDeviceTest extends BaseTest {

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
     * Test login functionality across all devices
     */
    @Test(dataProvider = "allDevices", priority = 1,
          description = "Perform login on all devices (Desktop, Tablet, Mobile)",
          groups = {TestConstants.TAG_RESPONSIVE, TestConstants.TAG_SMOKE})
    @Description("Tests login functionality across Desktop, iPad, and Mobile devices to ensure consistent behavior")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Cross-Device Login")
    public void testLoginAcrossAllDevices(String deviceName, String deviceType) {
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
        
        // Step 3: Verify login page elements are visible
        Allure.step("Verify login page elements are visible on " + deviceName, () -> {
            Assert.assertTrue(loginPage.isUsernameFieldVisible(), 
                "Username field should be visible on " + deviceName);
            Assert.assertTrue(loginPage.isPasswordFieldVisible(), 
                "Password field should be visible on " + deviceName);
            Assert.assertTrue(loginPage.isLoginButtonVisible(), 
                "Login button should be visible on " + deviceName);
        });
        
        // Step 4: Perform login
        Allure.step("Perform login on " + deviceName, () -> {
            loginPage.login(TestConstants.TEST_USERNAME, TestConstants.TEST_PASSWORD);
            // Wait for page to process login
            page.waitForTimeout(3000);
        });
        
        // Step 5: Verify login success
        Allure.step("Verify login is successful on " + deviceName, () -> {
            boolean loginSuccess = loginPage.isLoginSuccessful();
            Assert.assertTrue(loginSuccess, 
                String.format("Login should be successful on %s (%s)", deviceName, deviceType));
        });
        
        // Step 6: Capture screenshot after login
        Allure.step("Capture screenshot after login on " + deviceName, () -> {
            ScreenshotUtils.captureScreenshot(page, "login_success_" + deviceType.toLowerCase(), deviceName);
        });
        
        // Step 7: Display results
        System.out.println("========================================");
        System.out.println("Device: " + deviceName + " (" + deviceType + ")");
        System.out.println("Viewport: " + viewportWidth + "x" + viewportHeight);
        System.out.println("URL: " + page.url());
        System.out.println("Page Title: " + page.title());
        System.out.println("Login Status: SUCCESS");
        System.out.println("User Menu Visible: " + loginPage.isUserMenuVisible());
        System.out.println("========================================");
        
        // Step 8: Add success information to Allure
        Allure.addAttachment("Login Result", 
            String.format("Device: %s\nLogin: SUCCESS\nUser Menu Visible: %s", 
                deviceName, loginPage.isUserMenuVisible()));
    }
}

