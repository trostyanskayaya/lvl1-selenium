package utils;

import core.DriverSingleton;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class WindowUtil {
    private static final Logger log = LoggerFactory.getLogger(WindowUtil.class);

    private WindowUtil() {}

    public static int getHandlesCount() {
        return DriverSingleton.getDriver().getWindowHandles().size();
    }

    public static String getCurrentHandle() {
        return DriverSingleton.getDriver().getWindowHandle();
    }

    public static Set<String> getHandles() {
        return DriverSingleton.getDriver().getWindowHandles();
    }

    public static void switchToNewTab(String currentHandle, int countBeforeClick) {
        log.info("Переключаюсь на новую вкладку");
        WaitUtil.waitForWithTimeout(ExpectedConditions.numberOfWindowsToBe(countBeforeClick + 1),
                "появление новой вкладки", DriverSingleton.getConfig().getPageLoadTimeout());
        Set<String> handles = getHandles();
        handles.remove(currentHandle);
        DriverSingleton.getDriver().switchTo().window(handles.iterator().next());
        JsUtil.waitForPageReady();
    }

    public static String getCurrentUrl() {
        return DriverSingleton.getDriver().getCurrentUrl();
    }

    public static void switchToTab(String handle) {
        log.info("Переключаюсь на вкладку: " + handle);
        DriverSingleton.getDriver().switchTo().window(handle);
        JsUtil.waitForPageReady();
    }

    public static void closeCurrentTab() {
        log.info("Закрываю текущую вкладку");
        DriverSingleton.getDriver().close();
    }

}
