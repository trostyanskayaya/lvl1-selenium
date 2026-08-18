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

    public static String getBodyText() {
        return (String) ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("get_body_text.js"));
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
        WaitUtil.waitForWithTimeout(driver -> ((JavascriptExecutor) driver)
                        .executeScript(JsReader.read("wait_for_page_ready.js")),
                "загрузка страницы",
                DriverSingleton.getConfig().getPageLoadTimeout());
    }

}
