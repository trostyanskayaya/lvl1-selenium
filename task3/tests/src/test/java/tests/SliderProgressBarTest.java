package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MainPage;
import pages.Menu;
import pages.SliderPage;

public class SliderProgressBarTest extends TestBase {
    @Test
    public void testSliderProgressBar() {
        log.info("1. Открываю главную страницу");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(),  mainPage.getName() + " форма не загрузилась");

        log.info("2. Нажимаю кнопку Widgets");
        mainPage.clickWidgets();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");

        log.info("3. Нажимаю на пункт меню Slider");
        menu.clickSlider();
        SliderPage sliderPage = new SliderPage();
        Assert.assertTrue(sliderPage.isPageLoaded(),  sliderPage.getName() + " форма не загрузилась");

        log.info("4. Устанавливаю слайдеру корректное случайно сгенерированное значение");


    }
}
