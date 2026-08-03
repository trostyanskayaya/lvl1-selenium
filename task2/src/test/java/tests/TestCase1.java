package tests;

import base.TestBase;
import org.testng.annotations.Test;
import pages.AboutPage;
import pages.HomePage;

public class TestCase1 extends TestBase {
    @Test
    public void testOpenAbout() {
        HomePage homePage = new HomePage(driver);
        homePage.open(config.getBaseUrl());

        AboutPage aboutPage = homePage.clickAboutLink();
        aboutPage.aboutLoaded();
    }

}
