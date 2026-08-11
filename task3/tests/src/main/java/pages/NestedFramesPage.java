package pages;

import elements.Label;
import org.openqa.selenium.By;
import utils.FrameUtil;

public class NestedFramesPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@id='framesWrapper']//*[text()='Nested Frames']");
    private final Label parentFrameLocator = new Label(By.xpath("//body"), "Parent Frame locator");
    private final Label childFrameLocator = new Label(By.xpath("//p"), "Child Frame locator");
    private final String iframeId = "frame1";

    public NestedFramesPage() {
        super(PAGE_LOCATOR, "Nested Frames");
    }

    public String getParentFrameText() {
        FrameUtil.switchToFrame(By.tagName("iframe"));
        String parentText = parentFrameLocator.getText().trim();
        FrameUtil.switchToDefaultContent();
        return parentText;
    }

    public String getChildFrameText() {
        FrameUtil.switchToFrame(By.tagName("iframe"));
        FrameUtil.switchToFrame(0);
        String childText = childFrameLocator.getText().trim();
        FrameUtil.switchToDefaultContent();
        return childText;
    }

}
