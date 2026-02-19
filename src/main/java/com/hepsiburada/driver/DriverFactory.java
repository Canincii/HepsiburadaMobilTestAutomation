package com.hepsiburada.driver;

import com.hepsiburada.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {

    private static final Logger log = LoggerFactory.getLogger(DriverFactory.class);
    private static final ThreadLocal<AppiumDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static AppiumDriver initDriver() {
        if (driverThreadLocal.get() != null) {
            log.warn("Driver already initialized for current thread");
            return driverThreadLocal.get();
        }

        ConfigReader.init();
        String platform = ConfigReader.get("platform", "Android").trim();
        String appiumUrl = ConfigReader.get("appium.url", "http://127.0.0.1:4723");

        log.info("Initializing {} driver — Appium: {}", platform, appiumUrl);

        AppiumDriver driver;

        try {
            URL serverUrl = new URL(appiumUrl);

            driver = switch (platform.toLowerCase()) {
                case "android" -> createAndroidDriver(serverUrl);
                case "ios" -> createIOSDriver(serverUrl);
                default -> throw new IllegalArgumentException("Unsupported platform: " + platform);
            };
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium URL: " + appiumUrl, e);
        }

        int implicitWait = ConfigReader.getInt("implicit.wait", 10);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        driverThreadLocal.set(driver);
        log.info("Driver initialized for platform: {}", platform);

        return driver;
    }

    private static AndroidDriver createAndroidDriver(URL serverUrl) {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");

        setIfPresent(options, "android.udid", ConfigReader.get("android.udid"));
        setIfPresent(options, "android.device.name", ConfigReader.get("android.device.name"));
        setIfPresent(options, "android.platform.version", ConfigReader.get("android.platform.version"));
        setIfPresent(options, "android.app", ConfigReader.get("android.app"));
        setIfPresent(options, "android.app.package", ConfigReader.get("android.app.package"));
        setIfPresent(options, "android.app.activity", ConfigReader.get("android.app.activity"));

        options.setNoReset(ConfigReader.getBoolean("no.reset", false));
        options.setFullReset(ConfigReader.getBoolean("full.reset", false));
        options.setAutoGrantPermissions(ConfigReader.getBoolean("auto.grant.permissions", true));
        options.setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("new.command.timeout", 300)));

        return new AndroidDriver(serverUrl, options);
    }

    private static IOSDriver createIOSDriver(URL serverUrl) {
        XCUITestOptions options = new XCUITestOptions();
        options.setPlatformName("iOS");
        options.setAutomationName("XCUITest");

        setIfPresent(options, "ios.udid", ConfigReader.get("ios.udid"));
        setIfPresent(options, "ios.device.name", ConfigReader.get("ios.device.name"));
        setIfPresent(options, "ios.platform.version", ConfigReader.get("ios.platform.version"));
        setIfPresent(options, "ios.app", ConfigReader.get("ios.app"));
        setIfPresent(options, "ios.bundle.id", ConfigReader.get("ios.bundle.id"));

        options.setNoReset(ConfigReader.getBoolean("no.reset", false));
        options.setFullReset(ConfigReader.getBoolean("full.reset", false));
        options.setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("new.command.timeout", 300)));

        return new IOSDriver(serverUrl, options);
    }

    // Helper: set option only if value is non-null and non-blank
    private static void setIfPresent(UiAutomator2Options opts, String key, String value) {
        if (value == null || value.isBlank())
            return;
        switch (key) {
            case "android.udid" -> opts.setUdid(value);
            case "android.device.name" -> opts.setDeviceName(value);
            case "android.platform.version" -> opts.setPlatformVersion(value);
            case "android.app" -> opts.setApp(value);
            case "android.app.package" -> opts.setAppPackage(value);
            case "android.app.activity" -> opts.setAppActivity(value);
        }
    }

    private static void setIfPresent(XCUITestOptions opts, String key, String value) {
        if (value == null || value.isBlank())
            return;
        switch (key) {
            case "ios.udid" -> opts.setUdid(value);
            case "ios.device.name" -> opts.setDeviceName(value);
            case "ios.platform.version" -> opts.setPlatformVersion(value);
            case "ios.app" -> opts.setApp(value);
            case "ios.bundle.id" -> opts.setBundleId(value);
        }
    }

    public static AppiumDriver getDriver() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("Driver not initialized. Call DriverFactory.initDriver() first.");
        }
        return driver;
    }

    public static void quitDriver() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                log.info("Driver quit successfully");
            } catch (Exception e) {
                log.error("Error quitting driver: {}", e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }
    }
}
