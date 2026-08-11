package utils;

import core.DriverSingleton;
import org.openqa.selenium.Alert;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class AlertUtil {
    private static final Logger log = LoggerFactory.getLogger(AlertUtil.class);

    private AlertUtil() {
    }

    private static WebDriverWait getWait() {
        int timeout = DriverSingleton.getConfig().getTimeout();
        return new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(timeout));
    }

    private static Alert waitForAlert() {
        return getWait().until(ExpectedConditions.alertIsPresent());
    }

    public static String getText() {
        String text = waitForAlert().getText();
        log.info("текст алерта: '{}'", text);
        return text;
    }

    public static void accept() {
        log.info("принимаю алерт");
        waitForAlert().accept();
    }

    public static void sendKeys(String text) {
        log.info("Ввожу текст в алерт: '{}'", text);
        waitForAlert().sendKeys(text);
    }

    public static boolean isPresent() {
        try {
            waitForAlert();
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
