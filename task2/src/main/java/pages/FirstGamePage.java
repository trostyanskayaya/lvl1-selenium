package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FirstGamePage extends BasePage {
    private static final By FIRST_GAME_PAGE_DISPLAYED = By.xpath("//*[@class='game_area_purchase_game']//*[@data-price-final]");
    private static final By NAME = By.xpath("//*[@id='appHubAppName']");
    private static final By DATE = By.xpath("//*[@class='date']");
    private static final By PRICE = By.xpath("//*[@class='game_area_purchase_game']//*[@data-price-final]");
    public FirstGamePage(WebDriver driver) {
        super(driver);
    }

    public boolean firstGamePageDisplayed() {
        scrollToElement(FIRST_GAME_PAGE_DISPLAYED);
        return isDisplayed(FIRST_GAME_PAGE_DISPLAYED);
    }
    public String getName() {
        return getText(NAME).trim();
    }

    public LocalDate getReleaseDate() {
        String stringDate = getText(DATE).trim();
        return LocalDate.parse(stringDate, DateTimeFormatter.ofPattern("d MMM, yyyy", Locale.ENGLISH));
    }

    public double getPrice() {
        String strPrice = getText(PRICE).trim();
        if (strPrice.equalsIgnoreCase("Free") || strPrice.equalsIgnoreCase("Free to Play")) {
            return 0.0;
        }
        String intPrice = strPrice.replaceAll("[^0-9.]", "");
        return intPrice.isEmpty() ? 0.0 : Double.parseDouble(intPrice);
    }

}
