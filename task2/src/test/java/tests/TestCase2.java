package tests;

import base.TestBase;
import models.GameData;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.FirstGamePage;
import pages.HomePage;
import pages.TopSellersPage;

public class TestCase2 extends TestBase {

    @Test
    public void testTopSellersFilters() {
        HomePage homePage = new HomePage();
        homePage.open(config.getBaseUrl());

        homePage.navigateTopSellers();
        TopSellersPage topSellersPage = new TopSellersPage();
        topSellersPage.clickSeeMore();
        Assert.assertTrue(topSellersPage.isPageLoaded(), "Страница Лидеров продаж не открыта");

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

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertFalse(gameData.getName().isEmpty(), "Название первой игры пустое");
        softAssert.assertNotNull(gameData.getReleaseDate(), "Дата релиза первой игры не получена");
        softAssert.assertTrue(gameData.getPrice() >= 0.0, "Цена первой игры некорректна");
        softAssert.assertAll();

        topSellersPage.clickFirstGamePage();
        FirstGamePage firstGamePage = new FirstGamePage();
        Assert.assertTrue(firstGamePage.isPageLoaded(), "Страница игры не открыта");

        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertEquals(firstGamePage.getName(), gameData.getName(), "Названия игр не совпадают");
        softAssert2.assertEquals(firstGamePage.getReleaseDate(), gameData.getReleaseDate(), "Даты релиза не совпадают");
        softAssert2.assertEquals(firstGamePage.getPrice(), gameData.getPrice(), 0.01, "Цены не совпадают");
        softAssert2.assertAll();
    }
}