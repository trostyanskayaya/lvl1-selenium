package core;

import models.Config;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.JsonReader;

public class DriverSingleton {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static Config config;
    private static final Logger log = LoggerFactory.getLogger(DriverSingleton.class);

    private DriverSingleton() {
    }

    private static synchronized Config loadConfig() {
        if (config == null) {
            log.info("Загружаю конфиг");
            config = JsonReader.readJson("config.json", Config.class);
            log.info("Браузер: {}, URL: {}", config.getBrowser(), config.getBaseUrl());
        }
        return config;
    }

    public static WebDriver getDriver() {
        if (driverThreadLocal.get() == null) {
            Config cfg = loadConfig();
            String browser = System.getProperty("browser", cfg.getBrowser());
            cfg.setBrowser(browser);
            WebDriver driver = BrowserFactory.createDriver(cfg);
            driver.manage().window().maximize();
            driverThreadLocal.set(driver);
            log.info("Драйвер запущен");
        }
        return driverThreadLocal.get();
    }

    public static Config getConfig() {
        return loadConfig();
    }

    public static void closeDriver() {
        if (driverThreadLocal.get() != null) {
            try {
                log.info("Закрываю драйвер");
                driverThreadLocal.get().quit();
            } catch (Exception e) {
                log.error("Ошибка при закрытии драйвера", e);
            } finally {
                driverThreadLocal.remove();
                config = null;
            }
        }
    }
}