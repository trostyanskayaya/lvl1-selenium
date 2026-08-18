package pages;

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
    private final Button widgetsBtn = new Button(
            By.xpath("//a[@href='/widgets']"), "Widgets");

    public MainPage() {
        super(PAGE_LOCATOR, "Main Page");
    }

    public void clickWidgets() {
        widgetsBtn.click();
    }

    public void clickAlertFrameWindow() {
        alertsFrameWindowBtn.click();
    }

    public void clickElements() {
        elementsBtn.click();
    }

}
