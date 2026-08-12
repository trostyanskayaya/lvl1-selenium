package tests;

import base.TestBase;
import models.TestData;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.MainPage;
import pages.Menu;
import pages.RegistrationForm;
import pages.WebTablesPage;

public class TestCase3 extends TestBase {

    @Test(dataProvider = "userData")
    public static void testTables(TestData.TestCase3Data.User user) {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), "главная страница не загрузилась");
        mainPage.clickElements();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), "Меню не загрузилось");

        menu.clickWebTables();
        WebTablesPage webTablesPage = new WebTablesPage();
        Assert.assertTrue(webTablesPage.isPageLoaded(), "Форма WebTables не загрузилась");
        int rows = webTablesPage.getRowsCount();

        webTablesPage.clickAdd();
        RegistrationForm registrationForm = new RegistrationForm();
        Assert.assertTrue(registrationForm.isPageLoaded(), "Форма регистрации не загрузилась");

        registrationForm.dataEntryIntoTable(user);
        registrationForm.clickSubmit();
        Assert.assertTrue(registrationForm.isClosed(), "Форма регистрации не закрылась");

        Assert.assertEquals(webTablesPage.getRowsCount(), rows + 1, "Данные не добавились в таблицу");
        Assert.assertFalse(webTablesPage.isNotUserPresent(user), "новый пользователь не появился в таблице");
        rows = webTablesPage.getRowsCount();

        webTablesPage.deleteLastUser();
        Assert.assertEquals(webTablesPage.getRowsCount(), rows - 1, "Данные не удалились из таблицы");
        Assert.assertTrue(webTablesPage.isNotUserPresent(user), "новый пользователь не удалился из таблицы");

    }

    @DataProvider(name = "userData")
    public Object[][] userData() {
        return testData.getTestCase3().getUsers().stream()
                .map(user -> new Object[]{user})
                .toArray(Object[][]::new);
    }
}
