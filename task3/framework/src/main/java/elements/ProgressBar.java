package elements;

import org.openqa.selenium.By;
import utils.StringUtil;

public class ProgressBar extends BaseElement {
    public ProgressBar(By locator, String name) {
        super(locator, name);
    }

    public int getValueNow() {
        String text = findElement().getText();
        log.info("Текст прогрессбара: '{}'", text);
        int valueNow = StringUtil.getInt(text);
        log.info("Текущее значение прогрессбара '{}'", valueNow);
        return valueNow;
    }
}
