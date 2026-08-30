package elements;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class DropDown extends BaseElement {
    public DropDown(By locator, String name) {
        super(locator, name);
    }

    public void selectByIndex(int index) {
        log.info("Выбираю опцию по индексу '{}' в '{}'", index, name);
        new Select(findVisibleElement()).selectByIndex(index);
    }

    public void selectByValue(String value) {
        log.info("Выбираю опцию по значению '{}' в '{}'", value, name);
        new Select(findVisibleElement()).selectByValue(value);
    }

    public void selectByText(String text) {
        log.info("Выбираю опцию по тексту '{}' в '{}'", text, name);
        new Select(findVisibleElement()).selectByVisibleText(text);
    }

    public String getSelectedValue() {
        return new Select(findVisibleElement()).getFirstSelectedOption().getText();
    }
}
