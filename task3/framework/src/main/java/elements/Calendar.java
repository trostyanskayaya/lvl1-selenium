package elements;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class Calendar extends BaseElement {
    private final DropDown monthDropDown = new DropDown(By.cssSelector(".react-datepicker__month-select"),
            "month drop-down");
    private final DropDown yearDropDown = new DropDown(By.cssSelector(".react-datepicker__year-select"),
            "year drop-down");

    public Calendar(By locator, String name) {
        super(locator, name);
    }

    public void selectMonth(int month) {
        log.info("Выбираю месяц '{}'", month);
        monthDropDown.selectByIndex(month-1);
    }

    public void selectYear(int year) {
        log.info("Выбираю год '{}'", year);
        yearDropDown.selectByValue(String.valueOf(year));
    }

    public void selectDay(int day) {
        log.info("Выбираю день '{}'", day);
        Button dayLocator = new Button(By.xpath(
                "//*[contains(@class,'react-datepicker__day') " +
                        "and not(contains(@class,'outside-month')) and text()='" + day + "']"), "Day Button");
        dayLocator.click();
    }

    public void setDate(int year, int month, int day) {
        selectYear(year);
        selectMonth(month);
        selectDay(day);
    }

}
