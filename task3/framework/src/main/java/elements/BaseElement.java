package elements;

import core.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.JsUtil;
import utils.WaitUtil;



public abstract class BaseElement {
    protected static final Logger log = LoggerFactory.getLogger("test");
    protected final By locator;
    protected final String name;
    private final int timeout = DriverSingleton.getConfig().getTimeout();

    protected BaseElement(By locator, String name) {
        this.locator = locator;
        this.name = name;
    }

    protected WebElement findVisibleElement() {
        try {
            return WaitUtil.waitFor(
                    ExpectedConditions.visibilityOfElementLocated(locator),
                    "видимости элемента '" + name + "'");
        } catch (TimeoutException e) {
            log.error("Элемент '{}' не найден за отведённое время. Локатор: {}", name, locator);
            throw e;
        }
    }

    public void click() {
        log.info("Нажатие на элемент '{}'", name);
        JsUtil.scrollToCenter(findVisibleElement());
        WaitUtil.waitFor(ExpectedConditions.elementToBeClickable(locator),
                "кликабельности элемента " + name ).click();
    }

    public void clickWithJS() {
        log.info("JS-клик по элементу '{}'", name);
        JsUtil.clickWithJs(locator);
    }

    protected WebElement findPresentElement() {
        try {
            return WaitUtil.waitFor(ExpectedConditions.presenceOfElementLocated(locator),
                    "присутствия элемента " + name);
        } catch (TimeoutException e) {
            log.error("Элемент '{}' не найден за {} сек. Локатор: {}", name, timeout, locator);
            throw e;
        }
    }

    public String getAttributeWithoutClick(Attribute attribute) {
        return findPresentElement().getAttribute(attribute.getValue());
    }

    public String getAttribute(Attribute attribute) {
        return findVisibleElement().getAttribute(attribute.getValue());
    }

}
