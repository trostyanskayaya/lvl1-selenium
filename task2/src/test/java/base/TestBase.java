package base;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.DriverSingleton;
import models.Config;
import models.TestData;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.JsonReader;

import java.io.File;
import java.io.IOException;

public abstract class TestBase {
    protected Config config;
    protected TestData testData;


    @BeforeMethod
    public void setUp() throws IOException {
        DriverSingleton.getDriver();
        config = DriverSingleton.getConfig();
        testData = JsonReader.readJson("testdata.json", TestData.class);
        DriverSingleton.getDriver().get(config.getBaseUrl() + "/?l=english");
    }

    @AfterMethod
    public void tearDown() {
        DriverSingleton.closeDriver();
    }
}
