package pages;

import core.DriverSingleton;
import elements.Attribute;
import elements.Button;
import models.TestData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.TableUtil;

import java.util.List;

public class WebTablesPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='text-center' and text()='Web Tables']");
    private final Button addBtn = new Button(By.id("addNewRecordButton"), "addNewRecordButton");
    private static final By ROWS = By.xpath("//tbody//tr");
    private final RegistrationForm registrationForm = new RegistrationForm();

    public WebTablesPage() {
        super(PAGE_LOCATOR, "Web Tables Page");
    }

    public RegistrationForm getRegistrationForm() {
        return registrationForm;
    }

    public void clickAdd() {
        addBtn.click();
    }

    public int getRowsCount() {
        log.info("Ищу количество строк в таблице");
        return TableUtil.getRowsCount(ROWS);
    }

    public boolean isUserPresent(TestData.TestCase3Data.User user) {
        log.info("проверяю наличие пользователя");
        By newUserRow = By.xpath("//td[text()='" + user.getEmail() + "']");
        return TableUtil.isCellPresent(newUserRow);
    }

    public void deleteUser(TestData.TestCase3Data.User user) {
        log.info("удаляю пользователя с почтой: '{}'", user.getEmail());
        new Button(By.xpath("//tr[td[text()='" + user.getEmail() + "']]//span[contains(@id,'delete-record')]"),
                "Delete Button").click();
    }
}
