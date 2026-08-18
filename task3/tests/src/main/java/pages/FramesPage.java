package pages;

import core.DriverSingleton;
import elements.Label;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.FrameUtil;
import utils.WaitUtil;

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
        WaitUtil.waitFor(ExpectedConditions.presenceOfElementLocated(FRAME_CONTENT), "загрузка текста верхнего фрейма");
        Label upperFrameLabel = new Label(FRAME_CONTENT, "Upper Frame Text");
        String upperText = upperFrameLabel.getText().trim();
        FrameUtil.switchToDefaultContent();
        return upperText;
    }

    public String getLowerFrameText() {
        FrameUtil.switchToFrame(lowerFrameId);
        WaitUtil.waitFor(ExpectedConditions.presenceOfElementLocated(FRAME_CONTENT), "загрузка текста нижнего фрейма");
        Label lowerFrameLabel = new Label(FRAME_CONTENT, "Lower Frame Text");
        String lowerText = lowerFrameLabel.getText().trim();
        FrameUtil.switchToDefaultContent();
        return lowerText;
    }
}
