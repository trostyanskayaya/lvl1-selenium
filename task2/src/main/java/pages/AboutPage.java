package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AboutPage extends BasePage{
    private static final By ABOUT_DISPLAYED = By.xpath("//*[contains(@class,'gamers_in_game')]");
    private static final By GAMERS_ONLINE = By.xpath("//*[contains(*/@class,'gamers_online')]");
    private static final By GAMERS_IN_GAME = By.xpath("//*[contains(*/@class,'gamers_in_game')]");

    private final HeaderPage header;

    public AboutPage() {
        super(ABOUT_DISPLAYED);
        this.header = new HeaderPage();
    }

    public int getOnlinePlayers() {
        String text = getText(GAMERS_ONLINE).replaceAll("[^0-9]", "");
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    public int getInGamePlayers() {
        String text = getText(GAMERS_IN_GAME).replaceAll("[^0-9]", "");
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    public void clickStoreLink() {
        header.clickStore();
    }
}
