package pages;

import elements.Button;
import elements.Label;
import org.openqa.selenium.By;

public class AlertsPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.id("javascriptAlertsWrapper");
    private final Button alertBtn = new Button(By.id("alertButton"),
            "Click Button to see alert");
    private final Button confirmActionBtn = new Button(By.id("confirmButton"),
            "On button click, confirm box will appear");
    private final Button promptBtn = new Button(By.id("promtButton"),
            "On button click, prompt box will appear");
    private final Label confirmResult = new Label(By.id("confirmResult"), "Confirm Result");
    private final Label promptResult = new Label(By.id("promptResult"), "Prompt Result");

    public AlertsPage() {
        super(PAGE_LOCATOR, "Alerts Page");
    }

    public Label getPromptResult() {
        return promptResult;
    }

    public Label getConfirmResult() {
        return confirmResult;
    }

    public void clickAlertBtn() {
        alertBtn.click();
    }

    public void clickConfirmBtn() {
        confirmActionBtn.click();
    }

    public String getResult(Label label) {
        return label.getText();
    }

    public void clickPromptBtn() {
        promptBtn.click();
    }
}
