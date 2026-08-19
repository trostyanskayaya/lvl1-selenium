package elements;

public enum Attribute {
    VALUE("value"),
    STYLE("style"),
    CLASS("class"),
    HREF("href"),
    PLACEHOLDER("placeholder"),
    DISABLED("disabled"),
    ID("id"),
    MIN("min"),
    MAX("max"),
    ARIA_VALUE_NOW("aria-valuenow"),
    DOWNLOAD("download");

    private final String attributeName;

    Attribute(String attributeName) {
        this.attributeName = attributeName;
    }

    public String getValue() {
        return attributeName;
    }

}
