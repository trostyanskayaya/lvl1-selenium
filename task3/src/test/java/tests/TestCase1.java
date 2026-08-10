package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsFrameWindowsMenu;
import pages.AlertsPage;
import pages.MainPage;

public class TestCase1 extends TestBase {

    @Test
    public void testAlerts() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded());
        mainPage.clickAlertFrameWindow();

        AlertsFrameWindowsMenu menu = new AlertsFrameWindowsMenu();
        Assert.assertTrue(menu.isPageLoaded());
        menu.clickAlert();

        AlertsPage alertsPage = new AlertsPage();
        Assert.assertTrue(alertsPage.isPageLoaded());

    }
}
