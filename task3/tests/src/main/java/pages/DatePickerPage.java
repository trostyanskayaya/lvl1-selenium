package pages;

import elements.Attribute;
import elements.Calendar;
import elements.TextField;
import org.openqa.selenium.By;
import utils.DateUtil;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DatePickerPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.id("datePickerContainer");
    private final TextField selectDate = new TextField(By.id("datePickerMonthYearInput"),
            "Select Date");
    private final TextField dateAndTime = new TextField(By.id("dateAndTimePickerInput"),
            "Date And Time");
    private final Calendar calendar = new Calendar(By.xpath("//*[@class='react-datepicker']"),
            "Calendar");

    public DatePickerPage() {
        super(PAGE_LOCATOR, "Date Picker Page");
    }

    public LocalDate getSelectDateValue() {
        return DateUtil.parseDate(selectDate.getAttribute(Attribute.VALUE));
    }

    public LocalDateTime getDateTimeValue() {
        return DateUtil.parseDateTime(dateAndTime.getAttribute(Attribute.VALUE));
    }

    public void clickSelectDate() {
        selectDate.click();
    }

    public void clickDateTime() {
        dateAndTime.click();
    }

    public void setLeapDay() {
        log.info("Устанавливаю ближайшее 29 февраля");
        LocalDate leapDay = DateUtil.leapDay();
        calendar.setDate(leapDay.getYear(), leapDay.getMonthValue(), leapDay.getDayOfMonth());
    }

}
