package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.constants.TestConstants;
import com.automation.pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Login Test class
 * Example test demonstrating Page Object Model usage
 */
@Epic("Authentication")
@Feature("Login Functionality")
public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Verify successful login with valid credentials", 
          groups = {TestConstants.TAG_SMOKE, TestConstants.TAG_SANITY})
    @Description("Test to verify user can login successfully with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User Login")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(getPage());
        
        loginPage.navigateToLoginPage();
        loginPage.login(TestConstants.TEST_USERNAME, TestConstants.TEST_PASSWORD);
        
        Assert.assertTrue(loginPage.isLoginSuccessful(), 
                "Login should be successful with valid credentials");
    }

    @Test(priority = 2, description = "Verify login failure with invalid credentials",
          groups = {TestConstants.TAG_REGRESSION})
    @Description("Test to verify error message is displayed for invalid credentials")
    @Severity(SeverityLevel.NORMAL)
    @Story("User Login")
    public void testLoginWithInvalidCredentials() {
        LoginPage loginPage = new LoginPage(getPage());
        
        loginPage.navigateToLoginPage();
        loginPage.login(TestConstants.INVALID_USERNAME, TestConstants.INVALID_PASSWORD);
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for invalid credentials");
    }

    @Test(priority = 3, description = "Verify login page elements are visible",
          groups = {TestConstants.TAG_SANITY})
    @Description("Test to verify all login page elements are visible")
    @Severity(SeverityLevel.MINOR)
    @Story("Login Page UI")
    public void testLoginPageElements() {
        LoginPage loginPage = new LoginPage(getPage());
        
        loginPage.navigateToLoginPage();
        
        Assert.assertTrue(loginPage.isUsernameFieldVisible(), 
                "Username field should be visible");
        Assert.assertTrue(loginPage.isPasswordFieldVisible(), 
                "Password field should be visible");
        Assert.assertTrue(loginPage.isLoginButtonVisible(), 
                "Login button should be visible");
    }
}

