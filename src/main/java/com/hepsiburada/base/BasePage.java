package com.hepsiburada.base;

import com.hepsiburada.config.ConfigReader;
import com.hepsiburada.utils.WaitUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public abstract class BasePage {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final AppiumDriver driver;
    protected final WaitUtils waitUtils;

    protected BasePage(AppiumDriver driver) {
        this.driver = driver;
        int timeout = ConfigReader.getInt("explicit.wait", 15);
        this.waitUtils = new WaitUtils(driver, timeout);
    }

    protected WebElement find(By locator) {
        return waitUtils.waitForPresence(locator);
    }

    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }

    protected void click(By locator) {
        log.debug("Click: {}", locator);
        waitUtils.waitForClickable(locator).click();
    }

    protected void type(By locator, String text) {
        log.debug("Type '{}' into: {}", text, locator);
        WebElement element = waitUtils.waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void sendKeys(By locator, String text) {
        log.debug("SendKeys '{}' to: {}", text, locator);
        waitUtils.waitForVisibility(locator).sendKeys(text);
    }

    protected String getText(By locator) {
        return waitUtils.waitForVisibility(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitUtils.waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void waitForVisible(By locator) {
        waitUtils.waitForVisibility(locator);
    }

    protected void clickByIndex(By locator, int index) {
        log.debug("Click index {} of: {}", index, locator);
        List<WebElement> elements = waitUtils.waitForAllVisible(locator);
        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " out of bounds for " + elements.size() + " elements");
        }
        elements.get(index).click();
    }

    protected void scrollToText(String visibleText) {
        log.debug("Scroll to text: '{}'", visibleText);
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"" + visibleText + "\"))"));
    }

    protected void navigateBack() {
        driver.navigate().back();
    }
}
