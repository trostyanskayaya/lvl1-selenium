package tests;

import base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MainPage;
import pages.Menu;
import pages.UploadAndDownloadPage;
import utils.FileUtil;
import utils.JsUtil;

public class TestCase7 extends TestBase {

    @Test
    public void testFiles() {
        MainPage mainPage = new MainPage();
        Assert.assertTrue(mainPage.isPageLoaded(), mainPage.getName() + " форма не загрузилась");
        mainPage.clickElements();

        Menu menu = new Menu();
        Assert.assertTrue(menu.isPageLoaded(), menu.getName() + " форма не загрузилась");
        menu.clickUploadAndDownload();

        UploadAndDownloadPage uploadAndDownloadPage = new UploadAndDownloadPage();
        Assert.assertTrue(uploadAndDownloadPage.isPageLoaded(), uploadAndDownloadPage.getName() + " форма не загрузилась");
        String downloadFileName = uploadAndDownloadPage.getFileName();

        uploadAndDownloadPage.clickDownload();
        FileUtil.waitForDownload(downloadFileName);
        Assert.assertTrue(FileUtil.isFileDownloaded(downloadFileName), "Файл не был скачан");

        uploadAndDownloadPage.clickUpload(downloadFileName);
        Assert.assertTrue(uploadAndDownloadPage.isFileUploaded(downloadFileName), "Файл не загрузился на страницу");
    }
}
