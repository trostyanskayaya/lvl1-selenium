package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final HeaderPage header;
    private static final By TOP_SELLERS_LINK = By.xpath("//*[@id='tab_topsellers_content_trigger']");
    public HomePage() {
        super(TOP_SELLERS_LINK);
        this.header = new HeaderPage();
    }

    public void clickAboutLink() {
        header.clickAbout();
    }

    public void open(String url) {
        openURL(url);
    }

    public void navigateTopSellers() {
        scrollToElement(TOP_SELLERS_LINK);
        waitExplicit(TOP_SELLERS_LINK);
        click(TOP_SELLERS_LINK);
    }


}
