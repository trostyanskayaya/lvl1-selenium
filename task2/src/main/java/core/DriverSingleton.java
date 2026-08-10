package core;

import models.Config;
import org.openqa.selenium.WebDriver;
import utils.JsonReader;

public class DriverSingleton {
    private static WebDriver driver;
    private static Config config;

    private DriverSingleton() {
    }

    private static Config loadConfig() {
        if (config == null) {
            config = JsonReader.readJson("config.json", Config.class);
        }
        return config;
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            Config cfg = loadConfig();
            driver = BrowserFactory.createDriver();
        }
        return driver;
    }

    public static Config getConfig() {
        return loadConfig();
    }

    public static void closeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            config = null;
        }
    }
}
