package pages;

import core.DriverSingleton;
import elements.Label;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.FrameUtil;
import utils.JsUtil;

public class NestedFramesPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@id='framesWrapper']//*[text()='Nested Frames']");

    public NestedFramesPage() {
        super(PAGE_LOCATOR, "Nested Frames");
    }

    public String getParentFrameText() {
        FrameUtil.switchToFrame(By.tagName("iframe"));
        String parentText = JsUtil.getBodyText();
        log.info("Текст родительского фрейма: '{}'", parentText);
        FrameUtil.switchToDefaultContent();
        return parentText;
    }

    public String getChildFrameText() {
        FrameUtil.switchToFrame(By.tagName("iframe"));
        FrameUtil.switchToFrame(0);
        Label childLabel = new Label(By.tagName("p"), "Child Frame Text");
        String childText = childLabel.getText();
        log.info("Текст дочернего фрейма: '{}'", childText);
        FrameUtil.switchToDefaultContent();
        return childText;
    }

}
