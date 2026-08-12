package pages;

import core.DriverSingleton;
import elements.Attribute;
import elements.Button;
import models.TestData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WebTablesPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='text-center' and text()='Web Tables']");
    private final Button addBtn = new Button(By.id("addNewRecordButton"), "addNewRecordButton");
    private static final By ROWS = By.xpath("//tr");
    private static final By DELETE_BUTTON = By.xpath("//span[contains(@id,'delete-record')]");


    public WebTablesPage() {
        super(PAGE_LOCATOR, "Web Tables Page");
    }

    public void clickAdd() {
        addBtn.click();
    }

    public int getRowsCount() {
        log.info("Ищу количество строк в таблице");
        return DriverSingleton.getDriver().findElements(ROWS).size();
    }

    public void deleteLastUser() {
        log.info("удаляю пользователя");
        List<WebElement> deleteBtns = DriverSingleton.getDriver().findElements(DELETE_BUTTON);
        WebElement lastWebElement = deleteBtns.get(deleteBtns.size()-1);
        String id = lastWebElement.getAttribute(Attribute.ID.getValue());
        new Button(By.id(id), "Delete Button").click();
    }

    public boolean isNotUserPresent(TestData.TestCase3Data.User user) {
        log.info("проверяю на отсутствие пользователя");
        By newUserRow = By.xpath("//td[text()='" + user.getEmail() + "']");
        return DriverSingleton.getDriver().findElements(newUserRow).isEmpty();
    }
}
