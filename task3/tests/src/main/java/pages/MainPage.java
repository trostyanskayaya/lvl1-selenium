package pages;

import elements.BaseElement;
import elements.Button;
import org.openqa.selenium.By;

public class MainPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='home-banner']");
    private final Button alertsFrameWindowBtn = new Button(By.xpath(
            "//a[@href='/alertsWindows']"),
            "Alerts, Frame & Windows");
    private final Button elementsBtn = new Button(By.xpath(
            "//a[@href='/elements']"),
            "Elements");

    public MainPage() {
        super(PAGE_LOCATOR, "Main Page");
    }

    public void clickAlertFrameWindow() {
        alertsFrameWindowBtn.click();
    }

    public void clickElements() {
        elementsBtn.click();
    }

}
