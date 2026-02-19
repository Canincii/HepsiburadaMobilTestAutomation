package com.hepsiburada.utils;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

// Appium sunucusunu programatik olarak başlatır/durdurur.
// CI/CD pipeline'ları için faydalıdır. Kullanmak için config'de auto.start.server=true yapın.
public final class AppiumServerManager {

    private static final Logger log = LoggerFactory.getLogger(AppiumServerManager.class);
    private static AppiumDriverLocalService service;

    private AppiumServerManager() {
    }

    public static void startServer(int port) {
        if (service != null && service.isRunning()) {
            log.info("Appium server already running on port {}", port);
            return;
        }

        log.info("Starting Appium server on port {}...", port);

        service = new AppiumServiceBuilder()
                .withIPAddress("127.0.0.1")
                .usingPort(port)
                .withArgument(GeneralServerFlag.BASEPATH, "/")
                .withArgument(GeneralServerFlag.LOG_LEVEL, "info")
                .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
                .withTimeout(Duration.ofSeconds(60))
                .build();

        service.start();
        log.info("Appium server started at: {}", service.getUrl());
    }

    public static void stopServer() {
        if (service != null && service.isRunning()) {
            service.stop();
            log.info("Appium server stopped");
        }
    }

    public static boolean isRunning() {
        return service != null && service.isRunning();
    }
}
