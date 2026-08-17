package core;

import models.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class BrowserFactory {
    private static final Logger log = LoggerFactory.getLogger(BrowserFactory.class);

    private BrowserFactory() {}

    public static WebDriver createDriver(Config config) {
        switch (config.getBrowser().toLowerCase()) {
            case "chrome":
                return createChrome(config);
            case "firefox":
                return createFirefox(config);
            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + config.getBrowser());
        }
    }

    private static WebDriver createChrome(Config config) {
        log.info("Создаю ChromeDriver, язык: {}", config.getLanguage());
        ChromeOptions options = new ChromeOptions();
        for (String argument : config.getChromeArguments()) {
            options.addArguments(argument);
        }

        String downloadsPath = Paths.get(config.getDownloadsPath()).toAbsolutePath().toString();
        log.info("Папка downloads для Chrome: {}", downloadsPath);

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", Paths.get("downloads").toAbsolutePath().toString());
        options.setExperimentalOption("prefs", prefs);
        return new ChromeDriver(options);
    }

    private static WebDriver createFirefox(Config config) {
        log.info("Создаю FirefoxDriver, язык: {}", config.getLanguage());
        FirefoxOptions options = new FirefoxOptions();
        for (String argument : config.getFirefoxArguments()) {
            options.addArguments(argument);
        }
        options.addPreference("intl.accept_languages", config.getLanguage());
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", Paths.get("downloads").toAbsolutePath().toString());
        options.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/octet-stream,image/jpeg");
        return new FirefoxDriver(options);
    }
}