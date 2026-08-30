package utils;

import core.DriverSingleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Paths;

public class FileUtil {
    private static final Logger log = LoggerFactory.getLogger(FileUtil.class);
    private static final String DOWNLOADS = PathUtil.resolve("downloads");

    private FileUtil() {}

    public static boolean isFileDownloaded(String fileName) {
        File file = Paths.get(DOWNLOADS, fileName).toFile();
        File chromeTempFile = new File(Paths.get(DOWNLOADS).toFile(), fileName + ".crdownload");
        File firefoxTempFile = new File(Paths.get(DOWNLOADS).toFile(), fileName + ".part");
        log.info("Проверяю наличие файла: {}", file.getAbsolutePath());
        return file.exists() && file.length() > 0 && !chromeTempFile.exists() && !firefoxTempFile.exists();
    }

    public static String getDownloadFilePath(String fileName) {
        return Paths.get(DOWNLOADS, fileName).toAbsolutePath().toString();
    }

    public static void waitForDownload(String fileName) {
        log.info("Жду загрузки файла: {}", fileName);
        WaitUtil.waitForWithTimeout(driver -> isFileDownloaded(fileName),
                "загрузки файла " + fileName, DriverSingleton.getConfig().getDownloadTimeout());
    }
}
