package tests;

import base.TestBase;
import models.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;
import utils.WindowUtil;

public class TestCase4 extends TestBase {
    @Test
    public void testHandles() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), mainPage.getName() + " форма не загрузилась");
        mainPage.clickAlertFrameWindow();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");
        menu.clickBrowserWindows();

        BrowserWindowsPage browserWindowsPage = new BrowserWindowsPage();
        Assert.assertTrue(browserWindowsPage.isPageLoaded(), browserWindowsPage.getName() + " форма не загрузилась");

        String startHandle = WindowUtil.getCurrentHandle();
        browserWindowsPage.clickNewTab();
        WindowUtil.switchToNewTab();

        SamplePage samplePage = new SamplePage();
        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertTrue(samplePage.isPageLoaded(), samplePage.getName() + " форма не загрузилась");
        softAssert1.assertTrue(WindowUtil.getCurrentUrl().contains(testData.getTestCase4().getSamplePageUrl()), "Открылась не та страница");
        softAssert1.assertAll();

        WindowUtil.closeCurrentTab();
        WindowUtil.switchToTab(startHandle);
        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertTrue(browserWindowsPage.isPageLoaded(), browserWindowsPage.getName() + " форма не загрузилась после закрытия вкладки");
        softAssert2.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась после закрытия вкладки");
        softAssert2.assertAll();

        menu.clickElements();
        Assert.assertTrue(menu.isElementsOpen(), "Список Elements не виден");

        menu.clickLinks();
        LinksPage linksPage = new LinksPage();
        Assert.assertTrue(linksPage.isPageLoaded(), linksPage.getName() + " форма не загрузилась");

        String handle = WindowUtil.getCurrentHandle();
        linksPage.clickHomeLink();
        WindowUtil.switchToNewTab();
        Assert.assertTrue(mainPage.isPageLoaded(), "Главная страница не открылась в новой вкладке");

        WindowUtil.switchToTab(handle);
        Assert.assertTrue(linksPage.isPageLoaded(), linksPage.getName() + " форма не загрузилась после переключения на прошлую вкладку");
    }
}
