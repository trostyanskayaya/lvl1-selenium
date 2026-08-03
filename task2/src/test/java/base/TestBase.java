package base;

import core.DriverSingleton;
import models.Config;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class TestBase {
    protected WebDriver driver;
    protected Config config;

    @BeforeMethod
    public void setUp() {
        driver = DriverSingleton.getDriver();
        config = DriverSingleton.getConfig();
    }

    @AfterMethod
    public void tearDown() {
        DriverSingleton.closeDriver();
    }
}
