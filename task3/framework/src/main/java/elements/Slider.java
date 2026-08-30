package elements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class Slider extends BaseElement {

    public Slider(By locator, String name) {
        super(locator, name);
    }

    public void setValue(int value, int currentValue) {
        log.info("Двигаю слайдер с {} до {}", currentValue, value);
        WebElement element = findVisibleElement();
        Keys key = value > currentValue ? Keys.ARROW_RIGHT : Keys.ARROW_LEFT;
        int steps = Math.abs(value - currentValue);
        for (int i = 0; i < steps; i++) {
            element.sendKeys(key);
        }
    }

    public int getCurrentValue() {
        int currentValue =  Integer.parseInt(getAttribute(Attribute.VALUE));
        log.info("Текущее значение слайдера '{}'", currentValue);
        return currentValue;
    }

    public int getMin() {
        int minValue = Integer.parseInt(getAttribute(Attribute.MIN));
        log.info("минимальное значение слайдера '{}'", minValue);
        return minValue;
    }

    public int getMax() {
        int maxValue = Integer.parseInt(getAttribute(Attribute.MAX));
        log.info("максимальное значение слайдера '{}'", maxValue);
        return maxValue;
    }
}
