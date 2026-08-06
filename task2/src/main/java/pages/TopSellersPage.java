package pages;

import models.GameData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class TopSellersPage extends BasePage {
    private static final By OS_CHECKBOX = By.xpath("//*[@data-loc='SteamOS + Linux']//span[@class='tab_filter_control_checkbox']");
    private static final By NUMBERS_OF_PLAYERS_CHECKBOX = By.xpath("//*[@data-loc='LAN Co-op']//span[@class='tab_filter_control_checkbox']");
    private static final By TAG_GAME = By.xpath("//*[@data-loc='Action']//span[@class='tab_filter_control_checkbox']");

    private static final By TOP_SELLERS_MORE = By.xpath("//*[@data-searchid='default']//span[text()='Top Sellers']");
    private static final By NUMBER_OF_PLAYERS = By.xpath("//*[text()='Narrow by number of players']");
    private static final By CHECK_NUMBERS_OF_PLAYERS = By.xpath("//*[text()='Narrow by number of players']/parent::div/following-sibling::div");

    private static final By TOP_SELLERS_DISPLAYED = By.xpath("//*[@class='pageheader full' and contains(text(),'Top Sellers')]");
    private static final By FIRST_GAME = By.cssSelector(".search_result_row");
    private static final By NAME_LOCATOR = By.cssSelector(".title");
    private static final By DATE_LOCATOR = By.cssSelector(".search_released");
    private static final By PRICE_LOCATOR = By.xpath("//*[@class='discount_prices']//*[@class='discount_final_price']");
    private static final By NUMBER_OF_RESULTS = By.xpath("//*[@class='search_results_count']");
    private static final By FOOTER = By.xpath("//footer");
    public TopSellersPage(WebDriver driver) {
        super(driver);
    }

    public void clickSeeMore() {
        scrollToElement(TOP_SELLERS_MORE);
        waitExplicit(TOP_SELLERS_MORE);
        click(TOP_SELLERS_MORE);
    }

    public boolean isTopSellersDisplayed() {
        return isDisplayed(TOP_SELLERS_DISPLAYED);
    }

//    public void selectSteamOsLinuxCheckbox() {
//        scrollToElement(STEAMOS_LINUX_CHECKBOX);
//        waitExplicit(STEAMOS_LINUX_CHECKBOX);
//        click(STEAMOS_LINUX_CHECKBOX);
//    }

    /*public void openNumberOfPlayers() {
        scrollDown();
        scrollDown();
        waitExplicit(CHECK_NUMBERS_OF_PLAYERS, 15);
        WebElement element = driver.findElement(CHECK_NUMBERS_OF_PLAYERS);

        String style = element.getCssValue("style");
        if (style.contains("display: none;")) {
            click(CHECK_NUMBERS_OF_PLAYERS);
        }
    }*/
    public void clickNumbersOfPlayers() {
        scrollToElement(NUMBER_OF_PLAYERS);
        waitExplicit(NUMBER_OF_PLAYERS);
        click(NUMBER_OF_PLAYERS);
    }
//    public void selectLanCoopCheckbox() {
//        scrollToEnd();
//        waitExplicit(COOPERATIVE_LAN_CHECKBOX);
//        click(COOPERATIVE_LAN_CHECKBOX);
//    }
//
//    public void selectActionCheckbox() {
//        scrollToElement(ACTION_GAME);
//        waitExplicit(ACTION_GAME);
//        click(ACTION_GAME);
//    }

    public GameData getFirstGame() {
        waitExplicit(FIRST_GAME);
        WebElement element = driver.findElement(FIRST_GAME);
        String name = element.findElement(NAME_LOCATOR).getText().trim();

        String stringDate = element.findElement(DATE_LOCATOR).getText().trim();
        LocalDate releaseDate = LocalDate.parse(stringDate, DateTimeFormatter.ofPattern("d MMM, yyyy", Locale.ENGLISH));


        String stringPrice = element.findElement(PRICE_LOCATOR).getText().trim().replace("$", "");
        double price = 0.0;
        if (stringPrice.equalsIgnoreCase("Free") || stringPrice.equalsIgnoreCase("Free to Play")) {
            price = 0.0;
        } else {
            String intPrice = stringPrice.replaceAll("[^0-9.]", "");
            price = intPrice.isEmpty() ? 0.0 : Double.parseDouble(intPrice);
        }

        return new GameData(name, releaseDate, price);
    }

    public FirstGamePage clickFirstGamePage() {
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        WebElement firstGame = wait.until(ExpectedConditions.elementToBeClickable(FIRST_GAME));
        firstGame.click();
        return new FirstGamePage(driver);
    }

    public int getResultsCount() {
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        waitExplicit(NUMBER_OF_RESULTS);
        String strCount = getText(NUMBER_OF_RESULTS);
        String count = strCount.replaceAll("[^0-9]", "");
        return count.isEmpty() ? 0 : Integer.parseInt(count);
    }

    public int getGamesCount() {
        scrollToEnd();
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        scrollToEnd();
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        scrollToEnd();
        waitExplicit(FIRST_GAME);
        return driver.findElements(FIRST_GAME).size();
    }

    public void selectFilter(String xpathLocator) {
        By filterLocator = By.xpath(xpathLocator);
        scrollToElement(filterLocator);
        waitExplicit(filterLocator);
        click(filterLocator);
    }

    public boolean isFilterSelected(String xpathLocator) {
        By filterLocator = By.xpath(xpathLocator);
        String className = driver.findElement(filterLocator).getAttribute("class");
        return className != null && className.contains("tab_filter_control_include");
    }
}
