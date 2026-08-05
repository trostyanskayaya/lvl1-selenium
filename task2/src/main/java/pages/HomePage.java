package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final HeaderPage header;
    private static final By TOP_SELLERS_LINK = By.xpath("//*[@id='tab_topsellers_content_trigger']");
    public HomePage(WebDriver driver) {
        super(driver);
        this.header = new HeaderPage(driver);
    }

    public AboutPage clickAboutLink() {
        header.clickAbout();
        return new AboutPage(driver);
    }

    public void open(String url) {
        openURL(url);
    }

    public TopSellersPage navigateTopSellers() {
        scrollToElement(TOP_SELLERS_LINK);
        waitExplicit(TOP_SELLERS_LINK,10);
        click(TOP_SELLERS_LINK);
        return new TopSellersPage(driver);
    }


}
