package pages;

import org.openqa.selenium.By;

import java.util.List;

public class LinksPage extends BaseForm{
    private static final By PAGE_LOCATOR = By.xpath("");

    public LinksPage() {
        super(PAGE_LOCATOR, "Links Page");
    }
}
