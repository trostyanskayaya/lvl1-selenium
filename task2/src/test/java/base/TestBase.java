package base;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.DriverSingleton;
import models.Config;
import models.TestData;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;

public abstract class TestBase {
    protected WebDriver driver;
    protected Config config;
    protected TestData testData;


    @BeforeMethod
    public void setUp() throws IOException {
        driver = DriverSingleton.getDriver();
        config = DriverSingleton.getConfig();
        ObjectMapper mapper = new ObjectMapper();
        testData = mapper.readValue(new File("src/test/resources/testData.json"), TestData.class);
        driver.get(config.getBaseUrl() + "/?l=english");
    }

    @AfterMethod
    public void tearDown() {
        DriverSingleton.closeDriver();
    }
}
