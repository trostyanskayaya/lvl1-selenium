package pages;

import core.DriverSingleton;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.JsReader;

import java.time.Duration;

public abstract class BasePage {
     private final By PAGE_LOCATOR;
     protected int timeout = DriverSingleton.getConfig().getTimeout();

    protected BasePage(By PAGE_LOCATOR) {
        this.PAGE_LOCATOR = PAGE_LOCATOR;
    }

    public boolean isPageLoaded() {
        try {
            waitExplicit(PAGE_LOCATOR);
            return !DriverSingleton.getDriver().findElements(PAGE_LOCATOR).isEmpty();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void click(By locator) {
        DriverSingleton.getDriver().findElement(locator).click();
    }

    protected void openURL(String url) {
        DriverSingleton.getDriver().get(url);
    }

    protected void sendText(By locator, String text) {
        DriverSingleton.getDriver().findElement(locator).sendKeys(text);
    }

    protected String getText(By locator) {
        return DriverSingleton.getDriver().findElement(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        return DriverSingleton.getDriver().findElement(locator).isDisplayed();
    }

    protected void scrollToElement(By locator) {
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("scroll_into_view.js"),
                        DriverSingleton.getDriver().findElement(locator));
    }

    protected void waitExplicit(By locator) {
        WebDriverWait wait = new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    protected void scrollToEnd() {
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("scroll_to_end.js"));
    }
    protected boolean isPageLoading() {
        return (Boolean) ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("check_page_loading.js"));
    }

    protected void waitForPageLoad() {
        WebDriverWait wait = new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(timeout));
        wait.until(webDriver -> !isPageLoading());
    }
    protected void clickWithJS(By locator) {
        WebElement element = DriverSingleton.getDriver().findElement(locator);
        ((JavascriptExecutor) DriverSingleton.getDriver())
                .executeScript(JsReader.read("click.js"), element);
    }
}
