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

        String startHandle = WindowUtil.getCurrentHandle();
        browserWindowsPage.clickNewTab();
        WindowUtil.switchToNewTab();

        SamplePage samplePage = new SamplePage();
        Assert.assertTrue(samplePage.isPageLoaded(), "Форма Sample Page не загрузилась");
        Assert.assertTrue(WindowUtil.getCurrentUrl().contains(testData.getTestCase4().getSamplePageUrl()), "Открылась не та страница");

        WindowUtil.closeCurrentTab();
        WindowUtil.switchToTab(startHandle);
        Assert.assertTrue(browserWindowsPage.isPageLoaded(), "Страница Browser Windows не загрузилась после закрытия вкладки");
        Assert.assertTrue(menu.isPageLoaded(), "меню не загрузилась после закрытия вкладки");

        menu.clickElements();
        Assert.assertTrue(menu.isElementsOpen(), "Список Elements не виден");

        menu.clickLinks();
        LinksPage linksPage = new LinksPage();
        Assert.assertTrue(linksPage.isPageLoaded(), "Форма Links Page не загрузилась");

        String handle = WindowUtil.getCurrentHandle();
        linksPage.clickHomeLink();
        WindowUtil.switchToNewTab();
        Assert.assertTrue(mainPage.isPageLoaded(), "Главная страница не открылась в новой вкладке");
        //Assert.assertEquals(WindowUtil.getCurrentUrl(), testData.getTestCase4().getHomePageUrl(), "Ссылка новой вкладки не соответствует главной странице");

        WindowUtil.switchToTab(handle);
        Assert.assertTrue(linksPage.isPageLoaded(), "Страница Links не загрузилась после переключения");
    }
}
