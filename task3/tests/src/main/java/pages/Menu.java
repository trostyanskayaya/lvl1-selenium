package pages;

import elements.Attribute;
import elements.Button;
import elements.Label;
import org.openqa.selenium.By;
import utils.WaitUtil;

public class Menu extends BaseForm {
    private static final String MENU_PREFIX = "//*[contains(@class,'left-pannel')]";
    private static final By PAGE_LOCATOR = By.xpath(MENU_PREFIX);

    private final Button alertsMenuItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/alerts']"), "Alerts");
    private final Button browserWindowsMenuItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/browser-windows']"), "Browser Windows");
    private final Button nestedFramesItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/nestedframes']"), "Nested Frames");
    private final Button framesItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/frames']"), "Frames");
    private final Button webTablesItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/webtables']"), "Web Tables");
    private final Button elementsItem = new Button(
            By.xpath(MENU_PREFIX + "//*[text()='Elements']"), "Elements");
    private final Label elementsOpen = new Label(
            By.xpath(MENU_PREFIX + "//a[@href='/links']/ancestor::div[contains(@class,'element-list')]"),
            "Elements");
    private final Button linksItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/links']"), "Links");
    private final Button uploadAndDownloadItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/upload-download']"), "Upload And Download Item");
    private final Button sliderItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/slider']"), "Slider");
    private final Button progressBarItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/progress-bar']"), "Progress Bar");
    private final Button datePickerItem = new Button(
            By.xpath(MENU_PREFIX + "//a[@href='/date-picker']"), "Date Picker");

    public Menu() {
        super(PAGE_LOCATOR, "Menu");
    }

    public void clickElements() {
        elementsItem.click();
    }

    public void clickDatePicker() {
        datePickerItem.clickWithJS();
    }

    public void clickSlider() {
        sliderItem.clickWithJS();
    }

    public void clickLinks() {
        linksItem.clickWithJS();
    }

    public void clickProgressBar() {
        progressBarItem.clickWithJS();
    }

    public boolean isElementsOpen() {
        WaitUtil.waitFor(driver -> !elementsOpen.getAttributeWithoutClick(Attribute.CLASS).contains("collapsing"), "открытие списка элементов");
        String classValue = elementsOpen.getAttributeWithoutClick(Attribute.CLASS);
        return classValue.contains("show");
    }

    public void clickUploadAndDownload() {
        uploadAndDownloadItem.clickWithJS();
    }

    public void clickAlert() {
        alertsMenuItem.click();
    }

    public void clickNestedFrames() {
        nestedFramesItem.clickWithJS();    }

    public void clickFrames() {
        framesItem.click();
    }

    public void clickWebTables() {
        webTablesItem.click();
    }

    public void clickBrowserWindows() {
        browserWindowsMenuItem.click();
    }
}
