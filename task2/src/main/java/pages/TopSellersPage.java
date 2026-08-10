package pages;

import core.DriverSingleton;
import models.GameData;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class TopSellersPage extends BasePage {
    private static final By TOP_SELLERS_MORE = By.xpath("//*[@data-searchid='default']//span[text()='Top Sellers']");
    private static final By NUMBER_OF_PLAYERS = By.xpath("//*[text()='Narrow by number of players']");

    private static final By TOP_SELLERS_DISPLAYED = By.xpath("//*[@class='pageheader full' and contains(text(),'Top Sellers')]");
    private static final By FIRST_GAME = By.cssSelector(".search_result_row");
    private static final By NAME_LOCATOR = By.cssSelector(".title");
    private static final By DATE_LOCATOR = By.cssSelector(".search_released");
    private static final By PRICE_LOCATOR = By.cssSelector(".discount_prices .discount_final_price");
    private static final By NUMBER_OF_RESULTS = By.xpath("//*[@class='search_results_count']");
    public TopSellersPage() {
        super(TOP_SELLERS_DISPLAYED);
    }



    public void clickSeeMore() {
        scrollToElement(TOP_SELLERS_MORE);
        waitExplicit(TOP_SELLERS_MORE);
        click(TOP_SELLERS_MORE);
    }

    public void clickNumbersOfPlayers() {
        scrollToElement(NUMBER_OF_PLAYERS);
        waitExplicit(NUMBER_OF_PLAYERS);
        click(NUMBER_OF_PLAYERS);
        waitForPageLoad();
    }

    public GameData getFirstGame() {
        waitExplicit(FIRST_GAME);
        List<WebElement> games = DriverSingleton.getDriver().findElements(FIRST_GAME);
        WebElement element = games.get(0);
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

    public void clickFirstGamePage() {
        waitExplicit(FIRST_GAME);
        List<WebElement> games = DriverSingleton.getDriver().findElements(FIRST_GAME);
        WebElement firstGame = games.get(0);
        WebDriverWait wait = new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.elementToBeClickable(firstGame));
        firstGame.click();
    }

    public int getResultsCount() {
        waitExplicit(NUMBER_OF_RESULTS);
        String strCount = getText(NUMBER_OF_RESULTS);
        String count = strCount.replaceAll("[^0-9]", "");
        return count.isEmpty() ? 0 : Integer.parseInt(count);
    }

    public int getGamesCount() {
        int currentCount = DriverSingleton.getDriver().findElements(FIRST_GAME).size();
        while (true) {
            scrollToEnd();
            try {
                new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(3))
                        .until(ExpectedConditions.numberOfElementsToBeMoreThan(FIRST_GAME, currentCount));
                currentCount = DriverSingleton.getDriver().findElements(FIRST_GAME).size();
            } catch (TimeoutException e) {
                break;
            }
        }
        return currentCount;
    }

    public void selectFilter(String xpathLocator) {
        By filterLocator = By.xpath(xpathLocator);
        scrollToElement(filterLocator);
        waitExplicit(filterLocator);

        WebElement firstResult = DriverSingleton.getDriver().findElement(FIRST_GAME);
        clickWithJS(filterLocator);
        new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(15))
                .until(ExpectedConditions.stalenessOf(firstResult));
        waitExplicit(FIRST_GAME);
    }
}