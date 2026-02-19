package com.hepsiburada.hooks;

import com.hepsiburada.config.ConfigReader;
import com.hepsiburada.driver.DriverFactory;
import com.hepsiburada.utils.AppiumServerManager;
import com.hepsiburada.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CucumberHooks {

    private static final Logger log = LoggerFactory.getLogger(CucumberHooks.class);

    @Before(order = 0)
    public void setUp(Scenario scenario) {
        log.info("══════════════════════════════════════════════════");
        log.info("Starting: {} | Tags: {}", scenario.getName(), scenario.getSourceTagNames());
        log.info("══════════════════════════════════════════════════");

        ConfigReader.init();

        if (ConfigReader.getBoolean("auto.start.server", false)) {
            AppiumServerManager.startServer(ConfigReader.getInt("appium.server.port", 4723));
        }

        DriverFactory.initDriver();
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                log.error("FAILED: {}", scenario.getName());
                try {
                    var driver = DriverFactory.getDriver();
                    byte[] screenshot = ScreenshotUtils.captureAsBytes(driver);
                    if (screenshot.length > 0) {
                        scenario.attach(screenshot, "image/png", "Failure_Screenshot");
                        ScreenshotUtils.attachToAllure(driver, "Failure: " + scenario.getName());
                    }
                } catch (IllegalStateException e) {
                    log.warn("Could not capture screenshot — driver not available");
                }
            } else {
                log.info("PASSED: {}", scenario.getName());
            }
        } finally {
            DriverFactory.quitDriver();
        }
    }
}
