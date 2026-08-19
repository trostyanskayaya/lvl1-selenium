package pages;

import elements.*;
import org.openqa.selenium.By;
import utils.RandomUtil;

public class SliderPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.id("sliderContainer");
    private final Label sliderValue = new Label(By.id("sliderValue"), "slider Value");
    private final Slider slider = new Slider(By.id("slider"), "slider") {
    };

    public SliderPage() {
        super(PAGE_LOCATOR, "Slider Page");
    }

    public int randomValue() {
        log.info("Получаю установленное сгенерированное значение");
        int randomValue = RandomUtil.randomInt(slider.getMin(), slider.getMax());
        slider.setValue(randomValue, slider.getCurrentValue());
        return randomValue;
    }

    public int getCurrentValue() {
        log.info("Получаю текущее значение");
        return Integer.parseInt(sliderValue.getAttributeWithoutClick(Attribute.VALUE));
    }
}
