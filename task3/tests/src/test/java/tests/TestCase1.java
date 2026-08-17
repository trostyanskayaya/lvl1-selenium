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

public class TestCase1 extends TestBase {

    @Test
    public void testAlerts() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), mainPage.getName() + " форма не загрузилась");
        mainPage.clickAlertFrameWindow();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");
        menu.clickAlert();

        AlertsPage alertsPage = new AlertsPage();
        Assert.assertTrue(alertsPage.isPageLoaded(), alertsPage.getName() + " форма не загрузилась");

        alertsPage.clickAlertBtn();
        Assert.assertEquals(AlertUtil.getText(), testData.getTestCase1().getAlertText(), "Текст алерта не соответствует заданному.");
        AlertUtil.accept();
        Assert.assertFalse(AlertUtil.isPresent(), "Алерт не закрылся");

        alertsPage.clickConfirmBtn();
        Assert.assertEquals(AlertUtil.getText(), testData.getTestCase1().getConfirmText(), "Текст подтверждения не соответствует заданному.");
        AlertUtil.accept();

        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertFalse(AlertUtil.isPresent(), "Подтверждение не закрылось");
        softAssert1.assertEquals(alertsPage.getResult(alertsPage.getConfirmResult()), testData.getTestCase1().getConfirmResultText(), "рядом с кнопкой нет текста" + testData.getTestCase1().getConfirmResultText());
        softAssert1.assertAll();

        alertsPage.clickPromptBtn();
        Assert.assertEquals(AlertUtil.getText(), testData.getTestCase1().getPromptText(), "Текст подсказки не соответствует заданному.");
        String randomStrPrompt = RandomUtil.randomStr();
        AlertUtil.sendKeys(randomStrPrompt);
        AlertUtil.accept();

        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertFalse(AlertUtil.isPresent(), "Подсказка не закрылась");
        softAssert2.assertTrue(alertsPage.getResult(alertsPage.getPromptResult()).contains(randomStrPrompt), "Текст результата подсказки не соответствует введенному");
        softAssert2.assertAll();

    }
}
