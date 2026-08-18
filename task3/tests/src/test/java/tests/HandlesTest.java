package tests;

import base.TestBase;
import models.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;
import utils.WindowUtil;

public class HandlesTest extends TestBase {
    @Test
    public void testHandles() {
        log.info("1. Открываю главную страницу");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), mainPage.getName() + " форма не загрузилась");
        log.info("2. Нажимаю на Alerts, Frame & Windows");
        mainPage.clickAlertFrameWindow();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");
        log.info("3. Нажимаю на пункт меню Browser Windows");
        menu.clickBrowserWindows();

        BrowserWindowsPage browserWindowsPage = new BrowserWindowsPage();
        Assert.assertTrue(browserWindowsPage.isPageLoaded(), browserWindowsPage.getName() + " форма не загрузилась");

        log.info("4. Открываю новую вкладку и переключаюсь на неё");
        String startHandle = WindowUtil.getCurrentHandle();
        int countBeforeClick = WindowUtil.getHandlesCount();
        browserWindowsPage.clickNewTab();
        WindowUtil.switchToNewTab(startHandle, countBeforeClick);

        log.info("5. Проверяю что открылась Sample Page");
        SamplePage samplePage = new SamplePage();
        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertTrue(samplePage.isPageLoaded(), samplePage.getName() + " форма не загрузилась");
        softAssert1.assertTrue(WindowUtil.getCurrentUrl().contains(testData.getTestCase4().getSamplePageUrl()), "Открылась не та страница");
        softAssert1.assertAll();

        log.info("6. Закрываю вкладку и возвращаюсь на исходную");
        WindowUtil.closeCurrentTab();
        WindowUtil.switchToTab(startHandle);
        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertTrue(browserWindowsPage.isPageLoaded(), browserWindowsPage.getName() + " форма не загрузилась после закрытия вкладки");
        softAssert2.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась после закрытия вкладки");
        softAssert2.assertAll();

        log.info("7. Открываю секцию Elements");
        menu.clickElements();
        Assert.assertTrue(menu.isElementsOpen(), "Список Elements не виден");

        log.info("8. Перехожу на Links");
        menu.clickLinks();
        LinksPage linksPage = new LinksPage();
        Assert.assertTrue(linksPage.isPageLoaded(), linksPage.getName() + " форма не загрузилась");

        log.info("9. Нажимаю на ссылку Home и переключаюсь на новую вкладку");
        String handle = WindowUtil.getCurrentHandle();
        int countBefore = WindowUtil.getHandlesCount();
        linksPage.clickHomeLink();
        WindowUtil.switchToNewTab(handle, countBefore);
        Assert.assertTrue(mainPage.isPageLoaded(), "Главная страница не открылась в новой вкладке");

        log.info("10. Возвращаюсь на страницу Links");
        WindowUtil.switchToTab(handle);
        Assert.assertTrue(linksPage.isPageLoaded(), linksPage.getName() + " форма не загрузилась после переключения на прошлую вкладку");
    }
}
