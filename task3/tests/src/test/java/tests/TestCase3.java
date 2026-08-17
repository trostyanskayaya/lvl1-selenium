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

public class TestCase3 extends TestBase {

    @Test(dataProvider = "userData")
    public static void testTables(TestData.TestCase3Data.User user) {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(),  mainPage.getName() + " форма не загрузилась");
        mainPage.clickElements();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");

        menu.clickWebTables();
        WebTablesPage webTablesPage = new WebTablesPage();
        Assert.assertTrue(webTablesPage.isPageLoaded(), webTablesPage.getName() + " форма не загрузилась");
        int rows = webTablesPage.getRowsCount();

        webTablesPage.clickAdd();
        Assert.assertTrue(webTablesPage.registrationForm.isPageLoaded(), webTablesPage.registrationForm.getName() + " форма не загрузилась");
        webTablesPage.registrationForm.dataEntryIntoTable(user);

        webTablesPage.registrationForm.clickSubmit();
        SoftAssert softAssert1 = new SoftAssert();
        softAssert1.assertTrue(webTablesPage.registrationForm.isClosed(), "Форма регистрации не закрылась");

        softAssert1.assertEquals(webTablesPage.getRowsCount(), rows + 1, "Данные не добавились в таблицу");
        softAssert1.assertFalse(webTablesPage.isNotUserPresent(user), "новый пользователь не появился в таблице");
        rows = webTablesPage.getRowsCount();
        softAssert1.assertAll();

        webTablesPage.deleteLastUser();
        SoftAssert softAssert2 = new SoftAssert();
        softAssert2.assertEquals(webTablesPage.getRowsCount(), rows - 1, "Данные не удалились из таблицы");
        softAssert2.assertTrue(webTablesPage.isNotUserPresent(user), "новый пользователь не удалился из таблицы");
        softAssert2.assertAll();

    }

    @DataProvider(name = "userData")
    public Object[][] userData() {
        return testData.getTestCase3().getUsers().stream()
                .map(user -> new Object[]{user})
                .toArray(Object[][]::new);
    }
}
