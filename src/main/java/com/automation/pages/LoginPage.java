package com.automation.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.automation.base.BasePage;
import com.automation.constants.TestConstants;
import com.microsoft.playwright.Page;

/**
 * Login Page Object Model
 * Example page class demonstrating POM pattern
 */
public class LoginPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    // Page Locators
    private static final String USERNAME_INPUT = "input[placeholder='Enter your email']";
    private static final String PASSWORD_INPUT = "input[placeholder='Enter your password']";
    private static final String LOGIN_BUTTON = "button:has-text('Login')";
    private static final String USER_LOGIN_MENU = ".user-login-wrap";
    private static final String LOGOUT_BUTTON = "h5:has-text('Logout')";
    private static final String CONFIRM_BUTTON = "button:has-text('Confirm')";
    private static final String SUCCESS_MESSAGE = ".user-login-wrap"; // Menu appears after login
    private static final String ERROR_MESSAGE = ".error, .alert, [role='alert']"; // Generic error selector

    /**
     * Constructor
     *
     * @param page Playwright Page instance
     */
    public LoginPage(Page page) {
        super(page);
    }

    /**
     * Navigate to login page
     */
    public void navigateToLoginPage() {
        logger.info("Navigating to login page");
        navigateTo(TestConstants.LOGIN_PAGE_URL);
        waitForPageLoad();
    }

    /**
     * Enter username
     *
     * @param username Username
     */
    public void enterUsername(String username) {
        logger.info("Entering username: {}", username);
        fillWithWait(USERNAME_INPUT, username);
    }

    /**
     * Enter password
     *
     * @param password Password
     */
    public void enterPassword(String password) {
        logger.info("Entering password");
        fillWithWait(PASSWORD_INPUT, password);
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        logger.info("Clicking login button");
        clickWithWait(LOGIN_BUTTON);
    }

    /**
     * Perform login
     *
     * @param username Username
     * @param password Password
     */
    public void login(String username, String password) {
        logger.info("Performing login with username: {}", username);
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Get success message text
     *
     * @return Success message
     */
    public String getSuccessMessage() {
        logger.debug("Getting success message");
        return getTextWithWait(SUCCESS_MESSAGE);
    }

    /**
     * Get error message text
     *
     * @return Error message
     */
    public String getErrorMessage() {
        logger.debug("Getting error message");
        return getTextWithWait(ERROR_MESSAGE);
    }

    /**
     * Check if login is successful
     * Verifies by checking if user menu is visible after login
     *
     * @return true if successful, false otherwise
     */
    public boolean isLoginSuccessful() {
        logger.debug("Checking if login is successful");
        // Wait a bit for page to load after login
        try {
            page.waitForTimeout(2000);
            // Check if user login menu is visible (indicates successful login)
            return isVisibleWithWait(USER_LOGIN_MENU);
        } catch (Exception e) {
            logger.error("Error checking login success: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Check if error message is displayed
     *
     * @return true if error displayed, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        logger.debug("Checking if error message is displayed");
        try {
            // Check if we're still on login page (indicates login failed)
            // or if error message is visible
            boolean stillOnLoginPage = isVisibleWithWait(LOGIN_BUTTON);
            boolean errorVisible = isVisibleWithWait(ERROR_MESSAGE);
            return errorVisible || (stillOnLoginPage && !isUserMenuVisible());
        } catch (Exception e) {
            logger.error("Error checking error message: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Click user login menu
     */
    public void clickUserLoginMenu() {
        logger.info("Clicking user login menu");
        clickWithWait(USER_LOGIN_MENU);
    }

    /**
     * Click logout button
     */
    public void clickLogout() {
        logger.info("Clicking logout button");
        // First click the menu if needed
        if (isVisibleWithWait(USER_LOGIN_MENU)) {
            clickUserLoginMenu();
            page.waitForTimeout(500);
        }
        clickWithWait(LOGOUT_BUTTON);
    }

    /**
     * Click confirm button (for logout confirmation)
     */
    public void clickConfirm() {
        logger.info("Clicking confirm button");
        clickWithWait(CONFIRM_BUTTON);
    }

    /**
     * Perform logout with confirmation
     */
    public void logout() {
        logger.info("Performing logout");
        clickLogout();
        if (isVisibleWithWait(CONFIRM_BUTTON)) {
            clickConfirm();
        }
    }

    /**
     * Check if username field is visible
     *
     * @return true if visible, false otherwise
     */
    public boolean isUsernameFieldVisible() {
        return isVisibleWithWait(USERNAME_INPUT);
    }

    /**
     * Check if password field is visible
     *
     * @return true if visible, false otherwise
     */
    public boolean isPasswordFieldVisible() {
        return isVisibleWithWait(PASSWORD_INPUT);
    }

    /**
     * Check if login button is visible
     *
     * @return true if visible, false otherwise
     */
    public boolean isLoginButtonVisible() {
        return isVisibleWithWait(LOGIN_BUTTON);
    }

    /**
     * Check if user login menu is visible (indicates user is logged in)
     *
     * @return true if visible, false otherwise
     */
    public boolean isUserMenuVisible() {
        return isVisibleWithWait(USER_LOGIN_MENU);
    }
}

