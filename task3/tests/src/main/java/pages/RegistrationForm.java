package pages;

import core.DriverSingleton;
import elements.Attribute;
import elements.Button;
import elements.TextField;
import models.TestData;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RegistrationForm extends  BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[text()='Registration Form']");
    private final Button submit = new Button(By.id("submit"), "submit");
    private final TextField firstName = new TextField(By.id("firstName"), "firstName");
    private final TextField lastName = new TextField(By.id("lastName"), "lastName");
    private final TextField email = new TextField(By.id("userEmail"), "email");
    private final TextField age = new TextField(By.id("age"), "age");
    private final TextField salary = new TextField(By.id("salary"), "salary");
    private final TextField department = new TextField(By.id("department"), "department");

    public RegistrationForm() {
        super(PAGE_LOCATOR, "Registration Form");
    }

    public void clickSubmit() {
        submit.click();
    }

    public void dataEntryIntoTable(TestData.TestCase3Data.User user) {
        firstName.input(user.getFirstName());
        lastName.input(user.getLastName());
        email.input(user.getEmail());
        age.input(user.getAge());
        salary.input(user.getSalary());
        department.input(user.getDepartment());
    }

    public boolean isClosed() {
        log.info("проверяю закрыта ли форма");
        try {
            new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(DriverSingleton.getConfig().getTimeout()))
                    .until(ExpectedConditions.invisibilityOfElementLocated(PAGE_LOCATOR));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

}
