package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FirstGamePage extends BasePage {
    private static final By FIRST_GAME_PAGE_DISPLAYED = By.xpath("//*[@class='game_area_purchase_game']//*[@data-price-final]");

    public FirstGamePage(WebDriver driver) {
        super(driver);
    }

    public void firstGamePageDisplayed() {
        scrollToElement(FIRST_GAME_PAGE_DISPLAYED);
        isDisplayed(FIRST_GAME_PAGE_DISPLAYED);
    }

}
