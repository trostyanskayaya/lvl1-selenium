package core;

import models.Config;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.JsonReader;

public class DriverSingleton {
    private static WebDriver driver;
    private static Config config;
    private static final Logger log = LoggerFactory.getLogger(DriverSingleton.class);

    private DriverSingleton() {
    }

    private static Config loadConfig() {
        if (config == null) {
            log.info("Загружаю конфиг");
            config = JsonReader.readJson("config.json", Config.class);
            log.info("Браузер: {}, URL: {}", config.getBrowser(), config.getBaseUrl());
        }
        return config;
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            Config cfg = loadConfig();
            driver = BrowserFactory.createDriver(cfg);
            log.info("Драйвер запущен");
        }
        return driver;
    }

    public static Config getConfig() {
        return loadConfig();
    }

    public static void closeDriver() {
        if (driver != null) {
            try {
                log.info("Закрываю драйвер");
                driver.quit();
            } catch (Exception e) {
                log.error("Ошибка при закрытии драйвера", e);
            } finally {
                driver = null;
                config = null;
            }
        }
    }
}