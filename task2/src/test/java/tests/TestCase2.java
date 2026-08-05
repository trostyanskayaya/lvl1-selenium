package tests;

import base.TestBase;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.TopSellersPage;

public class TestCase2 extends TestBase {

    @Test
    public void testTopSellersFilters() {
        HomePage homePage = new HomePage(driver);
        homePage.open(config.getBaseUrl());

        TopSellersPage topSellersPage = homePage.navigateTopSellers();
        topSellersPage.clickSeeMore();


    }
}
