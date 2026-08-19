package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MainPage;
import pages.Menu;
import pages.ProgressBarPage;
import pages.SliderPage;
import utils.RandomUtil;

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
        int randomValue = sliderPage.randomValue();
        Assert.assertEquals(randomValue, sliderPage.getCurrentValue(), "Установленное значение слайдера не соответствует текущему");
        log.info("Установленное значение: '{}'; Текущее значение: '{}'", randomValue, sliderPage.getCurrentValue());

        log.info("5. В левом меню выбираю пункт Progress Bar");
        menu.clickProgressBar();
        ProgressBarPage progressBarPage = new ProgressBarPage();
        Assert.assertTrue(progressBarPage.isPageLoaded(),  progressBarPage.getName() + " форма не загрузилась");

        log.info("6. Нажимаю на кнопку Start");
        progressBarPage.clickStartStopBtn();

        log.info("7. нажимаю на кнопку Stop, когда на полосе загрузки появится значение, равное возрасту инженера, выполняющего задание");
        int age = testData.getTestCase5().getAge();
        progressBarPage.waitForRequiredValue(age);
        int valueNow = progressBarPage.getValue();
        int marginError = testData.getTestCase5().getMarginError();
        log.info("Значение возраста: '{}'", age);
        log.info("Установленное значение: '{}'", valueNow);
        log.info("Допустимая погрешность: '{}'%", marginError);
        Assert.assertTrue(Math.abs(valueNow - age) <= marginError, "Установленное значение сильно отличается от требуемого");

    }
}
