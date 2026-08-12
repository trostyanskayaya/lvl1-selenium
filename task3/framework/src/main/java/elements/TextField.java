package elements;

import org.openqa.selenium.By;

public class TextField extends BaseElement {
    public TextField(By locator, String name) { super(locator, name); }

    public void input(String text) {
        log.info("Ввожу '{}' в поле '{}'", text, name);
        findElement().clear();
        findElement().sendKeys(text);
    }

    public String getValue() {
        return findElement().getText();
    }
}