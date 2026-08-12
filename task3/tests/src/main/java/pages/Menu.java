package pages;

import core.DriverSingleton;
import elements.Attribute;
import elements.Button;
import elements.Label;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Menu extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='left-pannel']");
    private final Button alertsMenuItem = new Button(
            By.xpath("//a[@href='/alerts']"), "Alerts");
    private final Button browserWindowsMenuItem = new Button(
            By.xpath("//a[@href='/browser-windows']"), "Browser Windows");
    private final Button nestedFramesItem = new Button(
            By.xpath("//span[text()='Nested Frames']"), "Nested Frames");
    private final Button framesItem = new Button(
            By.xpath("//a[@href='/frames']"), "Frames");
    private final Button webTablesItem = new Button(
            By.xpath("//a[@href='/webtables']"), "Web Tables");
    private final Button elementsItem = new Button(
            By.xpath("//*[text()='Elements']"), "Elements");
    private final Label elementsOpen = new Label(
            By.xpath("//a[@href='/links']/ancestor::div[contains(@class,'element-list')]"),
            "Elements");
    private final Button linksItem = new Button(
            By.xpath("//span[text()='Links']"), "Links");

    public Menu() {
        super(PAGE_LOCATOR, "Menu");
    }

    public void clickElements() {
        elementsItem.click();
    }

    public void clickLinks() {
        linksItem.click();
    }

    public boolean isElementsOpen() {
        new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(DriverSingleton.getConfig().getTimeout()))
                .until(driver -> !elementsOpen.getAttributeWithoutClick(Attribute.CLASS).contains("collapsing"));
        String classValue = elementsOpen.getAttributeWithoutClick(Attribute.CLASS);
        log.info("Атрибут class элемента Elements: {}", classValue);
        return classValue.contains("show");
    }

    public void clickAlert() {
        alertsMenuItem.click();
    }

    public void clickNestedFrames() {
        nestedFramesItem.click();    }

    public void clickFrames() {
        framesItem.click();
    }

    public void clickWebTables() {
        webTablesItem.click();
    }

    public void clickBrowserWindows() {
        browserWindowsMenuItem.click();
    }
}
