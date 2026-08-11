package models;

public class Config {
    private String baseUrl;
    private String browser;
    private int timeout;
    private String language;

    public String getBaseUrl() {
        return baseUrl;
    }
    public String getBrowser() {
        return browser;
    }

    public int getTimeout() {
        return timeout;
    }

    public String getLanguage() {
        return language;
    }
}
