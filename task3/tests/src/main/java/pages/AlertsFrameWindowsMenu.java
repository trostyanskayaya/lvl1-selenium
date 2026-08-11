package pages;

import elements.Button;
import org.openqa.selenium.By;

public class AlertsFrameWindowsMenu extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='left-pannel']");
    private final Button alertsMenuItem = new Button(
            By.xpath("//a[@href='/alerts']"), "Alerts");
    private final Button browserWindowsMenuItem = new Button(
            By.xpath("//a[@href='/browserWindows']"), "Browser Windows");

    public AlertsFrameWindowsMenu() {
        super(PAGE_LOCATOR, "Menu");
    }

    public void clickAlert() {
        alertsMenuItem.click();
    }

    public void clickBrowserWindows() {
        browserWindowsMenuItem.click();
    }
}
