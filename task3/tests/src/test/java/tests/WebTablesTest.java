package tests;

import base.TestBase;
import models.TestData;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.MainPage;
import pages.Menu;
import pages.RegistrationForm;
import pages.WebTablesPage;

public class WebTablesTest extends TestBase {

    @Test(dataProvider = "userData")
    public void testAddRemoveFromTables(TestData.TestCase3Data.User user) {
        log.info("1. Открываю главную страницу");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(),  mainPage.getName() + " форма не загрузилась");
        log.info("2. Нажимаю кнопку Elements");
        mainPage.clickElements();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");

        log.info("3. Нажимаю на пункт меню Web Tables");
        menu.clickWebTables();
        WebTablesPage webTablesPage = new WebTablesPage();
        Assert.assertTrue(webTablesPage.isPageLoaded(), webTablesPage.getName() + " форма не загрузилась");
        int rows = webTablesPage.getRowsCount();

        log.info("4. Добавляю пользователя: '{}'", user.getEmail());
        webTablesPage.clickAdd();
        Assert.assertTrue(webTablesPage.getRegistrationForm().isPageLoaded(), webTablesPage.getRegistrationForm().getName() + " форма не загрузилась");
        webTablesPage.getRegistrationForm().dataEntryIntoTable(user);

        log.info("5. Нажимаю кнопку Submit и проверяю, что пользователь добавился");
        webTablesPage.getRegistrationForm().clickSubmit();
        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertTrue(webTablesPage.getRegistrationForm().isClosed(), "Форма регистрации не закрылась");

        softAssert1.assertEquals(webTablesPage.getRowsCount(), rows + 1, "Данные не добавились в таблицу");
        softAssert1.assertTrue(webTablesPage.isUserPresent(user), "новый пользователь не появился в таблице");
        rows = webTablesPage.getRowsCount();
        softAssert1.assertAll();

        log.info("6. Удаляю пользователя и проверяю, что он удалился");
        webTablesPage.deleteUser(user);
        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertEquals(webTablesPage.getRowsCount(), rows - 1, "Данные не удалились из таблицы");
        softAssert2.assertFalse(webTablesPage.isUserPresent(user), "новый пользователь не удалился из таблицы");
        softAssert2.assertAll();

    }

    @DataProvider(name = "userData")
    public Object[][] userData() {
        return testData.getTestCase3().getUsers().stream()
                .map(user -> new Object[]{user})
                .toArray(Object[][]::new);
    }
}
