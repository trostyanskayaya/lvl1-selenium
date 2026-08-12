package pages;

import elements.Button;
import org.openqa.selenium.By;

public class BrowserWindowsPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='text-center' and text()='Browser Windows']");
    private final Button newTab = new Button(By.id("tabButton"), "New Tab");

    public BrowserWindowsPage() {
        super(PAGE_LOCATOR, "Browser Windows Page");
    }

    public void clickNewTab() {
        newTab.click();
    }

}
