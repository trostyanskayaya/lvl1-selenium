package utils;

import core.DriverSingleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FrameUtil {
    private static final Logger log = LoggerFactory.getLogger(FrameUtil.class);

    private FrameUtil() {}

    public static void switchToDefaultContent() {
        log.info("Возвращаюсь в самый верхний документ");
        DriverSingleton.getDriver().switchTo().defaultContent();
    }

    public static void switchToParentFrame() {
        log.info("Возвращаюсь на один уровень фрейма вверх");
        DriverSingleton.getDriver().switchTo().parentFrame();
    }

    public static void switchToFrame(int index) {
        log.info("Переключаюсь на фрейм по индексу '{}'", index);
        DriverSingleton.getDriver().switchTo().frame(index);
    }

    public static void switchToFrame(String name) {
        log.info("Переключаюсь на фрейм '{}'", name);
        DriverSingleton.getDriver().switchTo().frame(name);
    }
}
