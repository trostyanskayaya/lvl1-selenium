package core;

import models.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserFactory {
    private BrowserFactory() {}
    public static WebDriver createDriver() {
        Config config = DriverSingleton.getConfig();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-search-engine-choice-screen");
        options.addArguments("--lang=" + config.getLanguage());
        return new ChromeDriver(options);
    }
}
