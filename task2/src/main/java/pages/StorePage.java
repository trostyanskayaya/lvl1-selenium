package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class StorePage extends BasePage {
    private static final By STORE_DISPLAYED = By.xpath("//*[@id='module_special_offers']");

    public StorePage(WebDriver driver) {
        super(driver);
    }

    public boolean storeLoaded() {
        return isDisplayed(STORE_DISPLAYED);
    }
}
