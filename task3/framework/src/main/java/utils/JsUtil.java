package utils;

import core.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsUtil {
    private static final Logger log = LoggerFactory.getLogger(JsUtil.class);

    private JsUtil() {}

    public static void scrollToElement(By locator) {
        log.debug("Скроллю к элементу: {}", locator);
        WebElement element = DriverSingleton.getDriver().findElement(locator);
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("scroll_into_view.js"), element);
    }
}
