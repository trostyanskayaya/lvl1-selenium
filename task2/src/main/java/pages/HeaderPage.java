package pages;

import core.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HeaderPage extends BasePage {
    private static final By STORE_LINK = By.xpath("//*[@role='navigation']//a[contains(text(), 'STORE')]");
    private static final By COMMUNITY_LINK = By.xpath("");
    private static final By ABOUT_LINK = By.xpath("//*[@class='supernav_container']//a[contains(text(), 'About')]");
    private static final By SUPPORT_LINK = By.xpath("");

    public HeaderPage(By PAGE_LOCATOR) {
        super(PAGE_LOCATOR);
    }

    public HeaderPage() {
        super(STORE_LINK);
    }

    public void clickStore() {
        click(STORE_LINK);
    }
    public void clickCommunity() {
        DriverSingleton.getDriver().findElement(COMMUNITY_LINK).click();
    }
    public void clickAbout() {
        click(ABOUT_LINK);
    }
    public void clickSupport() {
        DriverSingleton.getDriver().findElement(SUPPORT_LINK).click();
    }
}
