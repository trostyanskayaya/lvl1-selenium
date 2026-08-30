package elements;

import org.openqa.selenium.By;

public class Label extends BaseElement{

    public Label(By locator, String name) {
        super(locator, name);
    }

    public String getText() {
        log.info("Получаю текст лейбла '{}'", name);
        return findVisibleElement().getText();
    }
}
