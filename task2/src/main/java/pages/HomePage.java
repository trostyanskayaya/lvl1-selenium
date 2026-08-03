package pages;

import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final HeaderPage header;

    public HomePage(WebDriver driver) {
        super(driver);
        this.header = new HeaderPage(driver);
    }

    public AboutPage clickAboutLink() {
        header.clickAbout();
        return new AboutPage(driver);
    }

    public void open(String url) {
        openURL(url);
    }

}
