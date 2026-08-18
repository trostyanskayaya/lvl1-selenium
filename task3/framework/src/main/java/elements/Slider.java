package elements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class Slider extends BaseElement {

    public Slider(By locator, String name) {
        super(locator, name);
    }

    public void setValue(int value, int currentValue) {
        WebElement element = findElement();
        element.click();
        Keys key = value > currentValue ? Keys.ARROW_RIGHT : Keys.ARROW_LEFT;
        int steps = Math.abs(value - currentValue);
        for (int i = 0; i < steps; i++) {
            element.sendKeys(key);
        }
    }

    public int getCurrentValue() {
        return Integer.parseInt(getAttribute(Attribute.VALUE));
    }

    public int getMin() {
        return Integer.parseInt(getAttribute(Attribute.MIN));
    }

    public int getMax() {
        return Integer.parseInt(getAttribute(Attribute.MAX));
    }
}
