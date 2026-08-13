package utils;

import core.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class JsUtil {
    private static final Logger log = LoggerFactory.getLogger(JsUtil.class);

    private JsUtil() {}

    public static void scrollToElement(By locator) {
        log.debug("Скроллю к элементу: {}", locator);
        WebElement element = DriverSingleton.getDriver().findElement(locator);
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("scroll_into_view.js"), element);
    }

    public static String getBodyText() {
        return (String) ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("get_body_text.js"));
    }

    public static void scrollToEnd() {
        log.debug("Скроллю до конца страницы");
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("scroll_to_end.js"));
    }

    public static void clickWithJs(By locator) {
        WebElement element = DriverSingleton.getDriver().findElement(locator);
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("click.js"), element);
    }

    public static void scrollToCenter(WebElement element) {
        log.debug("Скроллю к элементу в центр");
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("scroll_into_view.js"), element);
    }

    public static void waitForPageReady() {
        new WebDriverWait(DriverSingleton.getDriver(),
                Duration.ofSeconds(DriverSingleton.getConfig().getTimeout()))
                .until(webDriver -> (Boolean) ((JavascriptExecutor) webDriver)
                        .executeScript(JsReader.read("wait_for_page_ready.js")));
    }

    public static String getElementText(WebElement element) {
        return (String) ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("get_element_text.js"), element);
    }
}
