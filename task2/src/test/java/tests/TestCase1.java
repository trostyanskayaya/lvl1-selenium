package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AboutPage;
import pages.HomePage;
import pages.StorePage;

public class TestCase1 extends TestBase {
    @Test
    public void testOpenAbout() {
        HomePage homePage = new HomePage(driver);
        homePage.open(config.getBaseUrl());

        AboutPage aboutPage = homePage.clickAboutLink();
        Assert.assertTrue(aboutPage.aboutLoaded(), "страница About не загружена");

        int onlinePlayers = aboutPage.getOnlinePlayers();
        int inGamePlayers = aboutPage.getInGamePlayers();
        Assert.assertTrue(onlinePlayers > 0, "Количество онлайн-игроков <= 0");
        Assert.assertTrue(inGamePlayers > 0, "Количество игроков в игре <= 0");
        boolean isLess = inGamePlayers < onlinePlayers;

        Assert.assertEquals(isLess, testData.getTestCase1().isCurrentPlayersLessThanOnline(), "Число игроков сейчас должно быть меньше, чем онлайн");

        StorePage storePage = aboutPage.clickStoreLink();
        Assert.assertTrue(storePage.storeLoaded(), "Страница магазина не загружена");

    }

}
