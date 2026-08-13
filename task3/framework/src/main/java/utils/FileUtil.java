package utils;

import core.DriverSingleton;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Paths;
import java.time.Duration;

public class FileUtil {
    private static final Logger log = LoggerFactory.getLogger(FileUtil.class);
    private static final String DOWNLOADS = "downloads";

    private FileUtil() {}

    public static boolean isFileDownloaded(String fileName) {
        File file = Paths.get(DOWNLOADS, fileName).toFile();
        File tempFile = new File(Paths.get(DOWNLOADS).toFile(),
                fileName.substring(0, fileName.lastIndexOf('.')) + ".tmp");
        log.info("Проверяю наличие файла: {}", file.getAbsolutePath());
        return file.exists() && file.length() > 0 && !tempFile.exists();
    }

    public static String getDownloadFilePath(String fileName) {
        return Paths.get(DOWNLOADS, fileName).toAbsolutePath().toString();
    }

    public static void waitForDownload(String fileName) {
        log.info("Жду загрузки файла: {}", fileName);
        new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(DriverSingleton
                .getConfig().getTimeout())).until(driver -> isFileDownloaded(fileName));
    }
}
