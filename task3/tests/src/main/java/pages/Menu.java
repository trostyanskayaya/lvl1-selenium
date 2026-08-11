package pages;

import elements.Button;
import org.openqa.selenium.By;

public class Menu extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='left-pannel']");
    private final Button alertsMenuItem = new Button(
            By.xpath("//a[@href='/alerts']"),
            "Alerts");
    private final Button browserWindowsMenuItem = new Button(
            By.xpath("//a[@href='/browserWindows']"),
            "Browser Windows");
    private final Button nestedFramesItem = new Button(
            By.xpath("//span[text()='Nested Frames']"),
            "Nested Frames");
    private final Button framesItem = new Button(
            By.xpath("//a[@href='/frames']"),
            "Frames");

    public Menu() {
        super(PAGE_LOCATOR, "Menu");
    }

    public void clickAlert() {
        alertsMenuItem.click();
    }

    public void clickBrowserWindows() {
        browserWindowsMenuItem.click();
    }

    public void clickNestedFrames() {
        nestedFramesItem.click();    }

    public void clickFrames() {
        framesItem.click();
    }
}
