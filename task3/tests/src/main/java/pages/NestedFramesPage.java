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
        WebElement body = DriverSingleton.getDriver().findElement(By.tagName("body"));
        String parentText = JsUtil.getElementText(body);
        log.info("Текст родительского фрейма: '{}'", parentText);
        FrameUtil.switchToDefaultContent();
        return parentText;
    }

    public String getChildFrameText() {
        FrameUtil.switchToFrame(By.tagName("iframe"));
        FrameUtil.switchToFrame(0);
        String childText = DriverSingleton.getDriver().findElement(By.tagName("p")).getText().trim();
        log.info("Текст дочернего фрейма: '{}'", childText);
        FrameUtil.switchToDefaultContent();
        return childText;
    }

}
