package models;

import java.util.List;
import java.util.Map;

public class Config {
    private String baseUrl;
    private String browser;
    private int timeout;
    private int downloadTimeout;
    private int pageLoadTimeout;
    private String language;
    private String downloadsPath;
    private List<String> chromeArguments;
    private List<String> firefoxArguments;

    public String getBaseUrl() {
        return baseUrl;
    }

    public List<String> getFirefoxArguments() {
        return firefoxArguments;
    }

    public List<String> getChromeArguments() {
        return chromeArguments;
    }

    public int getDownloadTimeout() {
        return downloadTimeout;
    }

    public int getPageLoadTimeout() {
        return pageLoadTimeout;
    }

    public String getBrowser() {
        return browser;
    }

    public void setBrowser(String browser) {
        this.browser = browser;
    }

    public int getTimeout() {
        return timeout;
    }

    public String getLanguage() {
        return language;
    }

    public String getDownloadsPath() {
        return downloadsPath;
    }
}
