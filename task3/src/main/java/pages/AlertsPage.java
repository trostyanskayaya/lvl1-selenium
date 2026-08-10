package pages;

import elements.Button;
import org.openqa.selenium.By;

public class AlertsPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.id("javascriptAlertsWrapper");
    //private final Button alertBtn = new Button(By)


    public AlertsPage() {
        super(PAGE_LOCATOR, "Alerts Page");
    }
}
