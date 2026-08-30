package pages;

import core.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.WaitUtil;

import java.time.Duration;

public abstract class BaseForm {
    private final By pageLocator;
    private final String pageName;
    private final int timeout = DriverSingleton.getConfig().getTimeout();
    protected static final Logger log = LoggerFactory.getLogger("test");

    public BaseForm(By pageLocator, String pageName) {
        this.pageLocator = pageLocator;
        this.pageName = pageName;
        log.info("загружаю страницу (форму): {}", pageName);
    }

    public String getName() {
        return pageName;
    }

    public boolean isPageLoaded() {
        try {
            WaitUtil.waitFor(ExpectedConditions.presenceOfElementLocated(pageLocator),
                    "загрузки формы " + pageName);
            return true;
        } catch (TimeoutException e) {
            log.warn("Форма '{}' не загрузилась за {} сек", pageName, timeout);
            return false;
        }
    }
}
