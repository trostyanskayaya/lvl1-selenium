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
        HomePage homePage = new HomePage();
        homePage.open(config.getBaseUrl());
        Assert.assertTrue(homePage.isPageLoaded(), "Главная страница не открыта");

        homePage.clickAboutLink();
        AboutPage aboutPage = new AboutPage();
        Assert.assertTrue(aboutPage.isPageLoaded(), "страница About не загружена");

        int onlinePlayers = aboutPage.getOnlinePlayers();
        int inGamePlayers = aboutPage.getInGamePlayers();
        Assert.assertTrue(onlinePlayers > 0, "Количество онлайн-игроков <= 0");
        Assert.assertTrue(inGamePlayers > 0, "Количество игроков в игре <= 0");
        boolean isLess = inGamePlayers < onlinePlayers;

        Assert.assertEquals(isLess, testData.getTestCase1().isCurrentPlayersLessThanOnline(), "Число игроков сейчас должно быть меньше, чем онлайн");

        aboutPage.clickStoreLink();
        StorePage storePage = new StorePage();
        Assert.assertTrue(storePage.isPageLoaded(), "Страница магазина не загружена");

    }

}
