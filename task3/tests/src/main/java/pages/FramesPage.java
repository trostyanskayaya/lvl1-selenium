package pages;

import core.DriverSingleton;
import elements.Label;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.FrameUtil;

import java.time.Duration;

public class FramesPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@id='framesWrapper']//*[text()='Frames']");
    private final String upperFrameId = "frame1";
    private final String lowerFrameId = "frame2";
    private static final By FRAME_CONTENT = By.id("sampleHeading");


    public FramesPage() {
        super(PAGE_LOCATOR, "Frames Page");
    }

    public String getUpperFrameText() {
        FrameUtil.switchToFrame(upperFrameId);
        new WebDriverWait(DriverSingleton.getDriver(),
                Duration.ofSeconds(DriverSingleton.getConfig().getTimeout()))
                .until(ExpectedConditions.presenceOfElementLocated(FRAME_CONTENT));
        String upperText = DriverSingleton.getDriver().findElement(FRAME_CONTENT).getText().trim();
        FrameUtil.switchToDefaultContent();
        return upperText;
    }

    public String getLowerFrameText() {
        FrameUtil.switchToFrame(lowerFrameId);
        new WebDriverWait(DriverSingleton.getDriver(),
                Duration.ofSeconds(DriverSingleton.getConfig().getTimeout()))
                .until(ExpectedConditions.presenceOfElementLocated(FRAME_CONTENT));
        String lowerText = DriverSingleton.getDriver().findElement(FRAME_CONTENT).getText().trim();
        FrameUtil.switchToDefaultContent();
        return lowerText;
    }
}
