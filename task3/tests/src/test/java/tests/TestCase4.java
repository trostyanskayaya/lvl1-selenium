package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;
import pages.BrowserWindowsPage;
import pages.MainPage;
import pages.Menu;

public class TestCase4 extends TestBase {
    @Test
    public static void testHandles() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), "главная страница не загрузилась");
        mainPage.clickAlertFrameWindow();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), "Меню не загрузилось");
        menu.clickBrowserWindows();

        BrowserWindowsPage browserWindowsPage = new BrowserWindowsPage();
        Assert.assertTrue(browserWindowsPage.isPageLoaded(), "форма Browser Windows Page не загрузилась");

        browserWindowsPage.clickNewTab();

    }
}
