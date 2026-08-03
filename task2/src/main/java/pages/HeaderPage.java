package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HeaderPage {
    private final WebDriver driver;
    private static final By STORE_LINK = By.xpath("//*[@class='mainmenu_contents_items']//a[@data-tooltip-content=\'.submenu_Store\']");
    private static final By COMMUNITY_LINK = By.xpath("//*[@class='mainmenu_contents_items']//a[@data-tooltip-content=\'.submenu_Community\']");
    private static final By ABOUT_LINK = By.xpath("//*[@class='supernav_container']//a[contains(text(), 'About')]");
    private static final By SUPPORT_LINK = By.xpath("//*[@class='mainmenu_contents_items']//a[@href='https://help.steampowered.com/en/']");

    public HeaderPage(WebDriver driver) {
        this.driver = driver;
    }
    public void clickStore() {
        driver.findElement(STORE_LINK).click();
    }
    public void clickCommunity() {
        driver.findElement(COMMUNITY_LINK).click();
    }
    public void clickAbout() {
        driver.findElement(ABOUT_LINK).click();
    }
    public void clickSupport() {
        driver.findElement(SUPPORT_LINK).click();
    }
}
