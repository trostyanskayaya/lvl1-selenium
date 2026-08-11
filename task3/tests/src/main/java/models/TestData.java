package models;

public class TestData {
    private TestCase1Data testCase1;
    private TestCase2Data testCase2;

    public TestCase1Data getTestCase1() {
        return testCase1;
    }

    public TestCase2Data getTestCase2() {
        return testCase2;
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

    public static class TestCase2Data {
        private String parentFrame;
        private String childFrame;

        public String getChildFrame() {
            return childFrame;
        }

        public String getParentFrame() {
            return parentFrame;
        }
    }
}
