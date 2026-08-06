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

        topSellersPage.selectSteamOsLinuxCheckbox();
        //topSellersPage.openNumberOfPlayers();
        topSellersPage.clickNumbersOfPlayers();
        topSellersPage.selectLanCoopCheckbox();
        topSellersPage.selectActionCheckbox();

        GameData gameData = topSellersPage.getFirstGame();
        FirstGamePage firstGamePage = topSellersPage.clickFirstGamePage();
        firstGamePage.firstGamePageDisplayed();

        Assert.assertEquals(firstGamePage.getName(), gameData.getName(), "Названия игр не совпадают");
        Assert.assertEquals(firstGamePage.getReleaseDate(), gameData.getReleaseDate(), "Даты релиза не совпадают");
        Assert.assertEquals(firstGamePage.getPrice(), gameData.getPrice(), 0.01, "Цены не совпадают");

    }
}
