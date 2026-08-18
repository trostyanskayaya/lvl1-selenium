package utils;

import core.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class TableUtil {
    private static final Logger log = LoggerFactory.getLogger(TableUtil.class);

    private TableUtil() {}

    public static int getRowsCount(By rowsLocator) {
        log.info("Считаю количество строк по локатору: {}", rowsLocator);
        return DriverSingleton.getDriver().findElements(rowsLocator).size();
    }

    public static boolean isCellPresent(By cellLocator) {
        return !DriverSingleton.getDriver().findElements(cellLocator).isEmpty();
    }

    public static WebElement getLastElement(By locator) {
        List<WebElement> elements = DriverSingleton.getDriver().findElements(locator);
        return elements.get(elements.size() - 1);
    }
}
