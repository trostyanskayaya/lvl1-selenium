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

public class TestCase2 extends TestBase {
    @Test
    public void testIframe() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), mainPage.getName() + " форма не загрузилась");
        mainPage.clickAlertFrameWindow();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");
        menu.clickNestedFrames();

        NestedFramesPage nestedFramesPage = new NestedFramesPage();
        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertTrue(nestedFramesPage.isPageLoaded(), nestedFramesPage.getName()+ " форма не загрузилась");

        String parentText = nestedFramesPage.getParentFrameText();
        softAssert1.assertTrue(parentText.contains(testData.getTestCase2().getParentFrame()), "В родительском фрейме отсутствует текст: " + testData.getTestCase2().getParentFrame());

        String childText = nestedFramesPage.getChildFrameText();
        softAssert1.assertTrue(childText.contains(testData.getTestCase2().getChildFrame()), "В дочернем фрейме отсутствует текст: " + testData.getTestCase2().getChildFrame());
        softAssert1.assertAll();

        menu.clickFrames();
        FramesPage framesPage = new FramesPage();

        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertTrue(framesPage.isPageLoaded(), framesPage.getName() + " форма не загрузилась");

        String upperText = framesPage.getUpperFrameText();
        String lowerText = framesPage.getLowerFrameText();
        softAssert2.assertEquals(upperText,lowerText, "Надпись из верхнего фрейма не соответствует надписи из нижнего");
        softAssert2.assertAll();
    }
}
