package elements;

import core.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.JsReader;

import java.time.Duration;
import java.util.List;


public abstract class BaseElement {
    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final By locator;
    protected final String name;
    private final int timeout = DriverSingleton.getConfig().getTimeout();

    protected BaseElement(By locator, String name) {
        this.locator = locator;
        this.name = name;
    }

    protected WebElement findElement() {
        try {
            return new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(timeout))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            log.error("Элемент '{}' не найден за {} сек. Локатор: {}", name, timeout, locator);
            throw e;
        }
    }

    protected List<WebElement> findElements() {
        try {
            new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(timeout))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return DriverSingleton.getDriver().findElements(locator);
        } catch (TimeoutException e) {
            log.error("Элементы '{}' не найдены за {} сек. Локатор: {}", name, timeout, locator);
            throw e;
        }
    }

    private void scrollToElement(By locator) {
        log.debug("Скроллю к элементу '{}'", name);
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("scroll_into_view.js"),
                        DriverSingleton.getDriver().findElement(locator));
    }

    public void click() {
        log.info("Нажатие на элемент '{}'", name);
        scrollToElement(locator);
        new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(timeout))
                .until(ExpectedConditions.elementToBeClickable(locator));
        findElement().click();
    }

    public void clickWithJS() {
        log.info("JS-клик по элементу '{}'", name);
        WebElement element = DriverSingleton.getDriver().findElement(locator);
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("click.js"), element);
    }

    public boolean isDisplayed() {
        try {
            return findElement().isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getAttribute(Attribute attribute) {
        return findElement().getAttribute(attribute.getValue());
    }

    public String getAttribute(String attribute) {
        return findElement().getAttribute(attribute);
    }
}
