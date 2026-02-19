package com.hepsiburada.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Logger log = LoggerFactory.getLogger(ConfigReader.class);
    private static Properties properties;

    private ConfigReader() {
    }

    public static synchronized void init() {
        if (properties != null)
            return;

        properties = new Properties();
        loadFromClasspath("config.properties");

        String env = System.getProperty("ENV", System.getenv("ENV"));
        if (env != null && !env.isBlank()) {
            String envFile = "config-" + env.toLowerCase().trim() + ".properties";
            log.info("Loading environment config: {}", envFile);
            loadFromClasspath(envFile);
        } else {
            log.info("No ENV specified, using default config.properties");
        }

        log.info("Configuration loaded — platform: {}, appium.url: {}",
                get("platform"), get("appium.url"));
    }

    private static void loadFromClasspath(String filename) {
        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream(filename)) {
            if (is != null) {
                properties.load(is);
            } else {
                log.warn("Config file not found: {}", filename);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config: " + filename, e);
        }
    }

    public static String get(String key) {
        if (properties == null)
            init();
        String sysVal = System.getProperty(key);
        return sysVal != null ? sysVal : properties.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        String val = get(key);
        return val != null ? val : defaultValue;
    }

    public static int getInt(String key, int defaultValue) {
        String val = get(key);
        if (val == null)
            return defaultValue;
        try {
            return Integer.parseInt(val.trim());
        } catch (NumberFormatException e) {
            log.warn("Invalid integer for key '{}': '{}', using default: {}", key, val, defaultValue);
            return defaultValue;
        }
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String val = get(key);
        if (val == null)
            return defaultValue;
        return Boolean.parseBoolean(val.trim());
    }

    public static synchronized void reset() {
        properties = null;
    }
}
