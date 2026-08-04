package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {
     protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected BasePage() {
    }

    protected void click(By locator) {
        driver.findElement(locator).click();
    }

    protected void openURL(String url) {
        driver.get(url);
    }

    protected void sendText(By locator, String text) {
        driver.findElement(locator).sendKeys(text);
    }

    protected String getText(By locator) {
        return driver.findElement(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        return driver.findElement(locator).isDisplayed();
    }
}
