package pages;

import core.DriverSingleton;
import elements.Button;
import elements.Label;
import elements.ProgressBar;
import org.openqa.selenium.By;
import utils.WaitUtil;

public class ProgressBarPage extends BaseForm{
    private static final By PAGE_LOCATOR = By.id("progressBar");
    private final ProgressBar progressBar = new ProgressBar(By.xpath("//*[@role='progressbar']"), "progressbar");
    private final Button startStopButton = new Button(By.id("startStopButton"), "Start and Stop Button");

    public ProgressBarPage() {
        super(PAGE_LOCATOR, "Progress Bar Page");
    }

    public void clickStartStopBtn() {
        startStopButton.click();
    }

    public int getValue() {
        return progressBar.getValueNow();
    }

    public void waitForRequiredValue(int requiredValue) {
        log.info("Устанавливаю требуемое значение {}", requiredValue);
        WaitUtil.waitForWithPolling(driver -> progressBar.getValueNow() >= requiredValue,
                "требуемое значение " + requiredValue, DriverSingleton.getConfig().getPageLoadTimeout(), DriverSingleton.getConfig().getPollingMs());
        startStopButton.click();
    }

}
