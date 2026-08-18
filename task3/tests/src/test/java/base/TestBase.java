package base;

import core.DriverSingleton;
import models.Config;
import models.TestData;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import utils.JsonReader;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;

public abstract class TestBase {
    protected Config config;
    protected TestData testData;
    protected static final Logger log = LoggerFactory.getLogger(TestBase.class);

    @BeforeMethod (alwaysRun = true)
    public void setUp(Method method) {
        MDC.put("testName", method.getName());
        log.info("Начало теста: {}", method.getName());
        config = DriverSingleton.getConfig();
        DriverSingleton.getDriver().get(config.getBaseUrl());
    }

    @BeforeClass
    public void setUpClass() {
        testData = JsonReader.readJson("testdata.json", TestData.class);
    }

    @AfterMethod (alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                log.error("Тест '{}' упал", result.getName());
                try {
                    byte[] screenshot = ((TakesScreenshot) DriverSingleton.getDriver()).getScreenshotAs(OutputType.BYTES);
                    String path = "screenshots/" + result.getName() + "_" + System.currentTimeMillis() + ".png";
                    Files.createDirectories(Paths.get("screenshots"));
                    Files.write(Paths.get(path), screenshot);
                    log.error("Скриншот сохранен: " + path);
                } catch (Exception e) {
                    log.error("Не удалось сохранить скриншот: {}", e.getMessage());
                }
            } else {
                log.info("Конец теста: {} — {}", result.getName(),
                        result.getStatus() == ITestResult.SUCCESS ? "PASSED" : "SKIPPED");
            }
        } finally {
            DriverSingleton.closeDriver();
            MDC.clear();
        }
    }

    @BeforeSuite
    public void beforeSuite() {
        try {
            log.info("Очищаю downloads");
            Path downloadsDir = Paths.get("downloads");
            if (Files.exists(downloadsDir)) {
                Files.walk(downloadsDir)
                        .sorted(Comparator.reverseOrder())
                        .forEach(path -> {
                            try {
                                Files.delete(path);
                            } catch (IOException e) {
                                log.error("Не удалось удалить: {}", path, e);
                            }
                        });
            }
            log.info("Пересоздаю папку downloads");
            Files.createDirectories(downloadsDir);
        } catch (IOException e) {
            log.error("Не удалось очистить папку downloads", e);
        }


        try {
            log.info("Очищаю скриншоты");
            Path screenshotsDir = Paths.get("screenshots");
            if (Files.exists(screenshotsDir)) {
                Files.walk(screenshotsDir)
                        .sorted(Comparator.reverseOrder())
                        .forEach(path -> {
                            try {
                                Files.delete(path);
                            } catch (IOException e) {
                                log.error("Не удалось удалить: {}", path, e);
                            }
                        });
            }
        } catch (IOException e) {
            log.error("Не удалось очистить папку скриншотов", e);
        }
    }
}
