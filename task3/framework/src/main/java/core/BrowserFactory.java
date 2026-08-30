package core;

import models.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.PathUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BrowserFactory {
    private static final Logger log = LoggerFactory.getLogger(BrowserFactory.class);
    private static final Set<String> PATH_KEYS = Set.of("download.default_directory",
            "browser.download.dir");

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

        options.setExperimentalOption("prefs", addPrefs(config.getChromePreferences()));
        return new ChromeDriver(options);
    }

    private static WebDriver createFirefox(Config config) {
        log.info("Создаю FirefoxDriver, язык: {}", config.getLanguage());
        FirefoxOptions options = new FirefoxOptions();
        for (String argument : config.getFirefoxArguments()) {
            options.addArguments(argument);
        }

        addPrefs(config.getFirefoxPreferences()).forEach(options::addPreference);
        return new FirefoxDriver(options);
    }

    private static Map<String, Object> addPrefs(Map<String, String> prefs) {
        Map<String, Object> result = new HashMap<>();
        prefs.forEach((key, value) -> {
            try {
                result.put(key, Integer.parseInt(value));
            } catch (NumberFormatException e) {
                if (PATH_KEYS.contains(key)) {
                    result.put(key, PathUtil.resolve(value));
                } else {
                    result.put(key, value);
                }
            }
        });
        return result;
    }
}