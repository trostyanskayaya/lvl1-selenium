package tests;

import base.TestBase;
import models.GameData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FirstGamePage;
import pages.HomePage;
import pages.TopSellersPage;

public class TestCase2 extends TestBase {

    @Test
    public void testTopSellersFilters() {
        HomePage homePage = new HomePage(driver);
        homePage.open(config.getBaseUrl());

        TopSellersPage topSellersPage = homePage.navigateTopSellers();
        topSellersPage.clickSeeMore();
        Assert.assertTrue(topSellersPage.isTopSellersDisplayed(), "Страница Лидеров продаж не открыта");

        String osLocator = testData.getTestCase2().getFilterOsLocator();
        topSellersPage.selectFilter(osLocator);

        topSellersPage.clickNumbersOfPlayers();
        String playersLocator = testData.getTestCase2().getFilterPlayersLocator();
        topSellersPage.selectFilter(playersLocator);

        String genreLocator = testData.getTestCase2().getFilterGenreLocator();
        topSellersPage.selectFilter(genreLocator);

        int gamesCount = topSellersPage.getGamesCount();
        int resultsCount = topSellersPage.getResultsCount();

        Assert.assertTrue(resultsCount > 0, "Поиск не дал результатов");
        Assert.assertTrue(gamesCount > 0, "Список игр на странице пуст");
        Assert.assertEquals(resultsCount, gamesCount, "Количество игр в списке не соответствует указанному количеству результатов");


        GameData gameData = topSellersPage.getFirstGame();
        Assert.assertFalse(gameData.getName().isEmpty(), "Название первой игры пустое");
        Assert.assertNotNull(gameData.getReleaseDate(), "Дата релиза первой игры не получена");
        Assert.assertTrue(gameData.getPrice() >= 0.0, "Цена первой игры некорректна");

        FirstGamePage firstGamePage = topSellersPage.clickFirstGamePage();
        Assert.assertTrue(firstGamePage.firstGamePageDisplayed(), "Страница игры не открыта");

        Assert.assertEquals(firstGamePage.getName(), gameData.getName(), "Названия игр не совпадают");
        //Assert.assertEquals(firstGamePage.getReleaseDate(), gameData.getReleaseDate(), "Даты релиза не совпадают");
        Assert.assertEquals(firstGamePage.getPrice(), gameData.getPrice(), 0.01, "Цены не совпадают");

    }
}