package utils;

import core.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

public class FrameUtil {
    private static final Logger log = LoggerFactory.getLogger(FrameUtil.class);

    private FrameUtil() {}

    public static void switchToDefaultContent() {
        log.info("Возвращаюсь в самый верхний документ");
        DriverSingleton.getDriver().switchTo().defaultContent();
    }

    public static void switchToParentFrame() {
        log.info("Возвращаюсь на один уровень фрейма вверх");
        DriverSingleton.getDriver().switchTo().parentFrame();
    }

    public static void switchToFrame(int index) {
        log.info("Переключаюсь на фрейм по индексу '{}'", index);
        if (isThereIndex(index)) {
            DriverSingleton.getDriver().switchTo().frame(index);
        }
    }

    private static boolean isThereIndex(int index) {
        List<WebElement> frames = DriverSingleton.getDriver().findElements(By.tagName("iframe"));
        if (index >= frames.size()) {
            throw new IllegalArgumentException("Фрейм с индексом " + index + " не существует. фреймов: всего " + frames.size());
        } else {
            return true;
        }
    }

    public static void switchToFrame(String name) {
        log.info("Переключаюсь на фрейм '{}'", name);
        DriverSingleton.getDriver().switchTo().frame(name);
        new WebDriverWait(DriverSingleton.getDriver(),
                Duration.ofSeconds(DriverSingleton.getConfig().getTimeout()))
                .until(webDriver -> ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState").equals("complete"));
    }

    public static void switchToFrame(By locator) {
        log.info("Переключаюсь на фрейм по локатору: {}", locator);
        WebElement frame = DriverSingleton.getDriver().findElement(locator);
        DriverSingleton.getDriver().switchTo().frame(frame);
        new WebDriverWait(DriverSingleton.getDriver(),
                Duration.ofSeconds(DriverSingleton.getConfig().getTimeout()))
                .until(driver -> {
                    String text = (String) ((JavascriptExecutor) driver)
                            .executeScript(JsReader.read("get_body_text.js"));
                    return text != null && !text.isEmpty();
                });
    }
}
