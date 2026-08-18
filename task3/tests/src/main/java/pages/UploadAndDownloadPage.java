package pages;

import elements.Attribute;
import elements.Button;
import elements.Label;
import elements.TextField;
import org.openqa.selenium.By;
import utils.FileUtil;

public class UploadAndDownloadPage extends BaseForm {
    private static final By PAGE_LOCATOR = By.xpath("//*[@class='text-center' and text()='Upload and Download']");
    private final Button downloadButton = new Button(By.id("downloadButton"), "download Button");
    private final TextField uploadFileButton = new TextField(By.id("uploadFile"), "uploadFile Button");
    private final Label uploadFilePath = new Label(By.id("uploadedFilePath"), "uploaded File Path");

    public UploadAndDownloadPage() {
        super(PAGE_LOCATOR, "Uploud And Download Page");
    }

    public void clickDownload() {
        downloadButton.click();
    }

    public void clickUpload(String fileName) {
        uploadFileButton.input(FileUtil.getDownloadFilePath(fileName));
    }

    public boolean isFileUploaded(String fileName) {
        log.info("Проверяю наличие файла на странице");
        return uploadFilePath.getText().contains(fileName);
    }

    public String getFileName() {
        log.info("Получаю название файла по атрибуту");
        return downloadButton.getAttribute(Attribute.DOWNLOAD);
    }
}
