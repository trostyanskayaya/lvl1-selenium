package pages;

import org.openqa.selenium.By;

public class SamplePage extends BaseForm {
    private static final By PAGE_LOCATOR = By.id("sampleHeading");

    public SamplePage() {
        super(PAGE_LOCATOR, "Sample Page");
    }
}
