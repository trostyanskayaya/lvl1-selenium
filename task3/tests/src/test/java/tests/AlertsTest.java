package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.Menu;
import pages.AlertsPage;
import pages.MainPage;
import utils.AlertUtil;
import utils.RandomUtil;

public class AlertsTest extends TestBase {

    @Test
    public void testAlertsButtonsShouldShowCorrectText() {
        log.info("1. Открываю главную страницу");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), mainPage.getName() + " форма не загрузилась");

        log.info("2. Нажимаю на Alerts, Frame & Windows");
        mainPage.clickAlertFrameWindow();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");

        log.info("3. Нажимаю на пункт меню Alerts");
        menu.clickAlert();

        AlertsPage alertsPage = new AlertsPage();
        Assert.assertTrue(alertsPage.isPageLoaded(), alertsPage.getName() + " форма не загрузилась");

        log.info("4. Нажимаю кнопку Click Button to see alert");
        alertsPage.clickAlertBtn();
        Assert.assertEquals(AlertUtil.getText(), testData.getTestCase1().getAlertText(), "Текст алерта не соответствует заданному.");
        log.info("5. Нажимаю кнопку ok");
        AlertUtil.accept();
        Assert.assertFalse(AlertUtil.isPresent(), "Алерт не закрылся");

        log.info("6. Нажимаю кнопку On button click, confirm box will appear");
        alertsPage.clickConfirmBtn();
        Assert.assertEquals(AlertUtil.getText(), testData.getTestCase1().getConfirmText(), "Текст подтверждения не соответствует заданному.");
        log.info("7. Нажимаю кнопку ok");
        AlertUtil.accept();

        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertFalse(AlertUtil.isPresent(), "Подтверждение не закрылось");
        softAssert1.assertEquals(alertsPage.getResult(alertsPage.getConfirmResult()), testData.getTestCase1().getConfirmResultText(), "рядом с кнопкой нет текста" + testData.getTestCase1().getConfirmResultText());
        softAssert1.assertAll();

        log.info("8. Нажимаю кнопку On button click, prompt box will appear");
        alertsPage.clickPromptBtn();
        Assert.assertEquals(AlertUtil.getText(), testData.getTestCase1().getPromptText(), "Текст подсказки не соответствует заданному.");
        String randomStrPrompt = RandomUtil.randomStr();
        log.info("9. Ввожу случайно сгенерированный текст");
        AlertUtil.sendKeys(randomStrPrompt);
        log.info("10. Нажимаю кнопку ok");
        AlertUtil.accept();

        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertFalse(AlertUtil.isPresent(), "Подсказка не закрылась");
        softAssert2.assertTrue(alertsPage.getResult(alertsPage.getPromptResult()).contains(randomStrPrompt), "Текст результата подсказки не соответствует введенному");
        softAssert2.assertAll();

    }
}
