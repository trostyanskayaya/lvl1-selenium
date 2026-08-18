package pages;

import elements.Button;
import org.openqa.selenium.By;

public class LinksPage extends BaseForm{
    private static final By PAGE_LOCATOR = By.id("linkWrapper");
    private final Button homeLink = new Button(By.id("simpleLink"), "Home Link");

    public LinksPage() {
        super(PAGE_LOCATOR, "Links Page");
    }

    public void clickHomeLink() {
        homeLink.click();
    }
}
