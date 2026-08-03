package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AboutPage extends BasePage{
    private static final By ABOUT_DISPLAYED = By.xpath("//*[contains(@class,'gamers_in_game')]");

    public AboutPage(WebDriver driver) {
        super(driver);
    }

    public void aboutLoaded() {
        isDisplayed(ABOUT_DISPLAYED);
    }
}
