package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.DatePickerPage;
import pages.MainPage;
import pages.Menu;
import utils.DateUtil;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class DatePickerTest extends TestBase {
    @Test
    public void testDatePickerTest() {
        log.info("1. Открываю главную страницу");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(),  mainPage.getName() + " форма не загрузилась");

        log.info("2. Нажимаю кнопку Widgets");
        mainPage.clickWidgets();
        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");

        log.info("3. На открывшейся странице в левом меню нажимаю пункт Date Picker");
        menu.clickDatePicker();
        DatePickerPage datePickerPage = new DatePickerPage();
        Assert.assertTrue(datePickerPage.isPageLoaded(), datePickerPage.getName() + " форма не загрузилась");

        log.info("4. Проверяю что поля показывают текущую дату и время");
        SoftAssert softAssert1 = new SoftAssert();
        LocalDate selectDate = datePickerPage.getSelectDateValue();
        log.info("Дата в поле Select Date: '{}'", selectDate);
        LocalDate selectDateNow = DateUtil.getDateNow();
        log.info("Дата в поле Select Date сейчас: '{}'", selectDateNow);
        softAssert1.assertEquals(selectDate, selectDateNow, "Select Date не соответствует текущей дате");
        LocalDateTime dateTime = datePickerPage.getDateTimeValue();
        log.info("Дата в поле Date and Time: '{}'", dateTime);
        LocalDateTime dateTimeNow = DateUtil.getDateTimeNow().truncatedTo(ChronoUnit.MINUTES);
        log.info("Дата в поле Date and Time сейчас: '{}'", dateTimeNow);
        softAssert1.assertEquals(dateTime, dateTimeNow, "Date and Time не соответствует текущей дате и времени");
        softAssert1.assertAll();

        log.info("5. Используя окно выбора даты, задаю дату ближайшего 29 февраля для SelectDate");
        datePickerPage.clickSelectDate();
        datePickerPage.setLeapDay();
        Assert.assertEquals(datePickerPage.getSelectDateValue(), DateUtil.leapDay(),
                "Дата не соответствует ближайшему 29 февраля");
    }
}
