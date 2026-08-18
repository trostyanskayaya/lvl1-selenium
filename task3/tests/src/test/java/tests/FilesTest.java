package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MainPage;
import pages.Menu;
import pages.UploadAndDownloadPage;
import utils.FileUtil;
import utils.JsUtil;

public class FilesTest extends TestBase {

    @Test
    public void testUploadDownloadFiles() {
        log.info("1. Открываю главную страницу");
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), mainPage.getName() + " форма не загрузилась");
        log.info("2. Нажимаю на Elements");
        mainPage.clickElements();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");
        log.info("3. Нажимаю на пункт меню Upload and Download");
        menu.clickUploadAndDownload();

        UploadAndDownloadPage uploadAndDownloadPage = new UploadAndDownloadPage();
        Assert.assertTrue(uploadAndDownloadPage.isPageLoaded(), uploadAndDownloadPage.getName() + " форма не загрузилась");

        log.info("4. Получаю имя файла и скачиваю его");
        String downloadFileName = uploadAndDownloadPage.getFileName();
        uploadAndDownloadPage.clickDownload();
        FileUtil.waitForDownload(downloadFileName);
        Assert.assertTrue(FileUtil.isFileDownloaded(downloadFileName), "Файл не был скачан");

        log.info("5. Загружаю скачанный файл обратно и проверяю результат");
        uploadAndDownloadPage.clickUpload(downloadFileName);
        Assert.assertTrue(uploadAndDownloadPage.isFileUploaded(downloadFileName), "Файл не загрузился на страницу");
    }
}
