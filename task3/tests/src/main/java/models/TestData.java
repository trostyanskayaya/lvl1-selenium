package models;

import java.util.List;

public class TestData {
    private TestCase1Data testCase1;
    private TestCase2Data testCase2;
    private TestCase3Data testCase3;
    private TestCase4Data testCase4;
    private TestCase5Data testCase5;

    public void setTestCase1(TestCase1Data testCase1) { this.testCase1 = testCase1; }
    public void setTestCase2(TestCase2Data testCase2) { this.testCase2 = testCase2; }
    public void setTestCase3(TestCase3Data testCase3) { this.testCase3 = testCase3; }
    public void setTestCase4(TestCase4Data testCase4) { this.testCase4 = testCase4; }
    public void setTestCase5(TestCase5Data testCase5) { this.testCase5 = testCase5; }

    public TestCase1Data getTestCase1() {
        return testCase1;
    }

    public TestCase2Data getTestCase2() {
        return testCase2;
    }

    public TestCase3Data getTestCase3() {
        return testCase3;
    }

    public TestCase4Data getTestCase4() {
        return testCase4;
    }

    public TestCase5Data getTestCase5() {
        return testCase5;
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

    public static class TestCase3Data {
        private List<User> users;

        public void setUsers(List<User> users) { this.users = users; }

        public List<User> getUsers() {
            return users;
        }

        public static class User {
            private String firstName;
            private String lastName;
            private String email;
            private String age;
            private String salary;
            private String department;

            public String getFirstName() { return firstName; }
            public void setFirstName(String firstName) { this.firstName = firstName; }
            public String getLastName() { return lastName; }
            public void setLastName(String lastName) { this.lastName = lastName; }
            public String getEmail() { return email; }
            public void setEmail(String email) { this.email = email; }
            public String getAge() { return age; }
            public void setAge(String age) { this.age = age; }
            public String getSalary() { return salary; }
            public void setSalary(String salary) { this.salary = salary; }
            public String getDepartment() { return department; }
            public void setDepartment(String department) { this.department = department; }
        }

    }

    public static class TestCase4Data {
        private String samplePageUrl;
        private String homePageUrl;

        public String getSamplePageUrl() { return samplePageUrl; }
        public void setSamplePageUrl(String samplePageUrl) { this.samplePageUrl = samplePageUrl; }
        public String getHomePageUrl() { return homePageUrl; }
        public void setHomePageUrl(String homePageUrl) { this.homePageUrl = homePageUrl; }
    }

    public static class TestCase5Data {
        private int age;
        private int marginError;

        public int getAge() {
            return age;
        }

        public int getMarginError() {
            return marginError;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public void setMarginError(int marginError) {
            this.marginError = marginError;
        }
    }
}
