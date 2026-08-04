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
        aboutPage.aboutLoaded();

        int onlinePlayers = aboutPage.getOnlinePlayers();
        int inGamePlayers = aboutPage.getInGamePlayers();

        Assert.assertTrue(onlinePlayers > inGamePlayers, "Число игроков сейчас должно быть меньше, чем онлайн");

        StorePage storePage = aboutPage.clickStoreLink();
        storePage.storeLoaded();

    }

}
