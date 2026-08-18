package tests;

import base.TestBase;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.FramesPage;
import pages.Menu;
import pages.MainPage;
import pages.NestedFramesPage;

public class IframeTest extends TestBase {
    @Test
    public void testTextsOfIframesMustMatch() {
        log.info("1. Открываю главную страницу");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), mainPage.getName() + " форма не загрузилась");
        log.info("2. Нажимаю на Alerts, Frame & Windows");
        mainPage.clickAlertFrameWindow();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");
        log.info("3. Нажимаю на пункт меню Nested Frames");
        menu.clickNestedFrames();

        log.info("4. Проверяю текст в родительском и дочернем фреймах");
        NestedFramesPage nestedFramesPage = new NestedFramesPage();
        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertTrue(nestedFramesPage.isPageLoaded(), nestedFramesPage.getName()+ " форма не загрузилась");

        String parentText = nestedFramesPage.getParentFrameText();
        softAssert1.assertTrue(parentText.contains(testData.getTestCase2().getParentFrame()), "В родительском фрейме отсутствует текст: " + testData.getTestCase2().getParentFrame());

        String childText = nestedFramesPage.getChildFrameText();
        softAssert1.assertTrue(childText.contains(testData.getTestCase2().getChildFrame()), "В дочернем фрейме отсутствует текст: " + testData.getTestCase2().getChildFrame());
        softAssert1.assertAll();

        log.info("5. Нажимаю на пункт меню Frames");
        menu.clickFrames();

        log.info("6. Проверяю что текст верхнего и нижнего фреймов совпадает");
        FramesPage framesPage = new FramesPage();

        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertTrue(framesPage.isPageLoaded(), framesPage.getName() + " форма не загрузилась");

        String upperText = framesPage.getUpperFrameText();
        String lowerText = framesPage.getLowerFrameText();
        softAssert2.assertEquals(upperText,lowerText, "Надпись из верхнего фрейма не соответствует надписи из нижнего");
        softAssert2.assertAll();
    }
}
