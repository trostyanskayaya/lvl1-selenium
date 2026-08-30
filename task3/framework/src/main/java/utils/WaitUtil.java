package utils;

import core.DriverSingleton;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.NoSuchElementException;

public class WaitUtil {
    private static final Logger log = LoggerFactory.getLogger(WaitUtil.class);

    private WaitUtil() {}

    public static <T> T waitFor(ExpectedCondition<T> condition, String description) {
        log.info("Ожидаю: '{}'", description);
        return new WebDriverWait(DriverSingleton.getDriver(),
                Duration.ofSeconds(DriverSingleton.getConfig().getTimeout()))
                .until(condition);
    }

    public static <T> T waitForWithTimeout(ExpectedCondition<T> condition, String description, int timeoutSeconds) {
        log.info("Ожидаю: '{}' (таймаут {} сек)", description, timeoutSeconds);
        return new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(timeoutSeconds))
                .until(condition);
    }

    public static <T> T waitForWithPolling(ExpectedCondition<T> condition, String description, int timeoutSeconds, long pollingMs) {
        log.info("Ожидаю: '{}' (таймаут {} сек, интервал {} мс)", description, timeoutSeconds, pollingMs);
        return new FluentWait<>(DriverSingleton.getDriver())
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(pollingMs))
                .ignoring(StaleElementReferenceException.class)
                .ignoring(NoSuchElementException.class)
                .until(condition);
    }
}
