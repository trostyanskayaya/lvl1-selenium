package tests;

import base.TestBase;
import models.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.WindowUtil;

public class TestCase4 extends TestBase {
    @Test
    public void testHandles() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), "главная страница не загрузилась");
        mainPage.clickAlertFrameWindow();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), "Меню не загрузилось");
        menu.clickBrowserWindows();

        BrowserWindowsPage browserWindowsPage = new BrowserWindowsPage();
        Assert.assertTrue(browserWindowsPage.isPageLoaded(), "форма Browser Windows Page не загрузилась");

        int countHandlesBeforeTab = WindowUtil.getHandlesCount();
        String startHandle = WindowUtil.getCurrentHandle();
        browserWindowsPage.clickNewTab();
        int countHandlesAfterTab = WindowUtil.getHandlesCount();
        WindowUtil.switchToNewTab();
        Assert.assertEquals(countHandlesAfterTab, countHandlesBeforeTab + 1, "Новая вкладка не открылась");

        SamplePage samplePage = new SamplePage();
        Assert.assertTrue(samplePage.isPageLoaded(), "Форма Sample Page не загрузилась");
        Assert.assertTrue(WindowUtil.getCurrentUrl().contains(testData.getTestCase4().getSamplePageUrl()), "Открылась не та страница");



    }
}
