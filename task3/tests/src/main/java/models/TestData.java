package models;

public class TestData {
    private TestCase1Data testCase1;

    public TestCase1Data getTestCase1() {
        return testCase1;
    }

    public void setTestCase1(TestCase1Data testCase1) {
        this.testCase1 = testCase1;
    }

    public static class TestCase1Data {
        private String alertText;
        private String confirmText;
        private String promptText;
        private String confirmResultText;

        public String getAlertText() { return alertText; }
        public String getConfirmText() { return confirmText; }
        public String getPromptText() { return promptText; }
        public String getConfirmResultText() { return confirmResultText; }
    }
}
