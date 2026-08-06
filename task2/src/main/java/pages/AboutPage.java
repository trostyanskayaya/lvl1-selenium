package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AboutPage extends BasePage{
    private static final By ABOUT_DISPLAYED = By.xpath("//*[contains(@class,'gamers_in_game')]");
    private static By GAMERS_ONLINE = By.xpath("//*[contains(@class,'gamers_online')]/parent::div");
    private static By GAMERS_IN_GAME = By.xpath("//*[contains(@class,'gamers_in_game')]/parent::div");

    private final HeaderPage header;

    public AboutPage(WebDriver driver) {
        super(driver);
        this.header = new HeaderPage(driver);
    }

    public boolean aboutLoaded() {
        return isDisplayed(ABOUT_DISPLAYED);
    }

    public int getOnlinePlayers() {
        String text = getText(GAMERS_ONLINE).replaceAll("[^0-9]", "");
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    public int getInGamePlayers() {
        String text = getText(GAMERS_IN_GAME).replaceAll("[^0-9]", "");
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    public StorePage clickStoreLink() {
        header.clickStore();
        return new StorePage(driver);
    }
}
