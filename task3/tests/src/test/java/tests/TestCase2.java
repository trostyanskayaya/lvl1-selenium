package tests;

import base.TestBase;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FramesPage;
import pages.Menu;
import pages.MainPage;
import pages.NestedFramesPage;

public class TestCase2 extends TestBase {
    @Test
    public void testIframe() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), "главная страница не загрузилась");
        mainPage.clickAlertFrameWindow();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), "Боковое меню не загрузилось");
        menu.clickNestedFrames();

        NestedFramesPage nestedFramesPage = new NestedFramesPage();
        Assert.assertTrue(nestedFramesPage.isPageLoaded(), "Форма NestedFramesPage не загрузилась");

        String parentText = nestedFramesPage.getParentFrameText();
        Assert.assertTrue(parentText.contains(testData.getTestCase2().getParentFrame()), "В родительском фрейме отсутствует текст: " + testData.getTestCase2().getParentFrame());

        String childText = nestedFramesPage.getChildFrameText();
        Assert.assertTrue(childText.contains(testData.getTestCase2().getChildFrame()), "В дочернем фрейме отсутствует текст: " + testData.getTestCase2().getChildFrame());

        menu.clickFrames();
        FramesPage framesPage = new FramesPage();
        Assert.assertTrue(framesPage.isPageLoaded(), "Форма Frames не загрузилась");

        String upperText = framesPage.getUpperFrameText();
        String lowerText = framesPage.getLowerFrameText();
        Assert.assertEquals(upperText,lowerText, "Надпись из верхнего фрейма не соответствует надписи из нижнего");
    }
}
