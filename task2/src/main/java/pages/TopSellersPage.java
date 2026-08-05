package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TopSellersPage extends BasePage {
    private static final By STEAMOS_LINUX_CHECKBOX = By.xpath("");
    private static final By COOPERATIVE_LAN_CHECKBOX = By.xpath("");
    private static final By ACTION_GAME = By.xpath("");

    private static final By TOP_SELLERS_MORE = By.xpath("//*[@data-searchid='default']//span[text()='Top Sellers']");

    public TopSellersPage(WebDriver driver) {
        super(driver);
    }

    public void clickSeeMore() {
        scrollToElement(TOP_SELLERS_MORE);
        waitExplicit(TOP_SELLERS_MORE, 5);
        click(TOP_SELLERS_MORE);
    }


}
