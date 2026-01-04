package com.automation.base;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Base Page class with common page operations
 * All page classes should extend this class
 */
public class BasePage {
    protected Page page;
    protected static final Logger logger = LogManager.getLogger(BasePage.class);

    /**
     * Constructor
     *
     * @param page Playwright Page instance
     */
    public BasePage(Page page) {
        this.page = page;
    }

    /**
     * Navigate to URL
     *
     * @param url URL to navigate (can be relative or absolute)
     */
    public void navigateTo(String url) {
        String fullUrl = url.startsWith("http") ? url : com.automation.config.ConfigReader.getBaseUrl() + url;
        logger.info("Navigating to: {}", fullUrl);
        page.navigate(fullUrl);
    }

    /**
     * Click on element
     *
     * @param selector Element selector
     */
    public void click(String selector) {
        logger.debug("Clicking on element: {}", selector);
        page.click(selector);
    }

    /**
     * Click on element with wait
     *
     * @param selector Element selector
     */
    public void clickWithWait(String selector) {
        logger.debug("Clicking on element with wait: {}", selector);
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE));
        page.click(selector);
    }

    /**
     * Fill input field
     *
     * @param selector Element selector
     * @param text     Text to fill
     */
    public void fill(String selector, String text) {
        logger.debug("Filling field {} with value: {}", selector, text);
        page.fill(selector, text);
    }

    /**
     * Fill input field with wait
     *
     * @param selector Element selector
     * @param text     Text to fill
     */
    public void fillWithWait(String selector, String text) {
        logger.debug("Filling field {} with wait: {}", selector, text);
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE));
        page.fill(selector, text);
    }

    /**
     * Get text content of element
     *
     * @param selector Element selector
     * @return Text content
     */
    public String getText(String selector) {
        logger.debug("Getting text from element: {}", selector);
        return page.locator(selector).textContent();
    }

    /**
     * Get text content with wait
     *
     * @param selector Element selector
     * @return Text content
     */
    public String getTextWithWait(String selector) {
        logger.debug("Getting text from element with wait: {}", selector);
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE));
        return page.locator(selector).textContent();
    }

    /**
     * Check if element is visible
     *
     * @param selector Element selector
     * @return true if visible, false otherwise
     */
    public boolean isVisible(String selector) {
        logger.debug("Checking visibility of element: {}", selector);
        return page.locator(selector).isVisible();
    }

    /**
     * Check if element is visible with wait
     *
     * @param selector Element selector
     * @return true if visible, false otherwise
     */
    public boolean isVisibleWithWait(String selector) {
        logger.debug("Checking visibility of element with wait: {}", selector);
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(5000));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Wait for element to be visible
     *
     * @param selector Element selector
     */
    public void waitForElement(String selector) {
        logger.debug("Waiting for element: {}", selector);
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE));
    }

    /**
     * Wait for element to be hidden
     *
     * @param selector Element selector
     */
    public void waitForElementHidden(String selector) {
        logger.debug("Waiting for element to be hidden: {}", selector);
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.HIDDEN));
    }

    /**
     * Get page title
     *
     * @return Page title
     */
    public String getTitle() {
        return page.title();
    }

    /**
     * Get current URL
     *
     * @return Current URL
     */
    public String getCurrentUrl() {
        return page.url();
    }

    /**
     * Take screenshot
     *
     * @param fileName Screenshot file name
     */
    public void takeScreenshot(String fileName) {
        logger.info("Taking screenshot: {}", fileName);
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(java.nio.file.Paths.get("target/screenshots/" + fileName))
                .setFullPage(true));
    }

    /**
     * Get Locator
     *
     * @param selector Element selector
     * @return Locator instance
     */
    public Locator getLocator(String selector) {
        return page.locator(selector);
    }

    /**
     * Wait for page load
     */
    public void waitForPageLoad() {
        logger.debug("Waiting for page load");
        page.waitForLoadState();
    }

    /**
     * Hover over element
     *
     * @param selector Element selector
     */
    public void hover(String selector) {
        logger.debug("Hovering over element: {}", selector);
        page.hover(selector);
    }

    /**
     * Select option from dropdown
     *
     * @param selector Element selector
     * @param value    Option value
     */
    public void selectOption(String selector, String value) {
        logger.debug("Selecting option '{}' from dropdown: {}", value, selector);
        page.selectOption(selector, value);
    }

    /**
     * Check checkbox
     *
     * @param selector Element selector
     */
    public void check(String selector) {
        logger.debug("Checking checkbox: {}", selector);
        page.check(selector);
    }

    /**
     * Uncheck checkbox
     *
     * @param selector Element selector
     */
    public void uncheck(String selector) {
        logger.debug("Unchecking checkbox: {}", selector);
        page.uncheck(selector);
    }

    /**
     * Get attribute value
     *
     * @param selector Element selector
     * @param attribute Attribute name
     * @return Attribute value
     */
    public String getAttribute(String selector, String attribute) {
        logger.debug("Getting attribute '{}' from element: {}", attribute, selector);
        return page.locator(selector).getAttribute(attribute);
    }
}

