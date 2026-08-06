package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TestData {
    private TestCase1Data testCase1;
    private TestCase2Data testCase2;

    public TestCase1Data getTestCase1() {
        return testCase1;
    }

    public void setTestCase1(TestCase1Data testCase1) {
        this.testCase1 = testCase1;
    }

    public TestCase2Data getTestCase2() {
        return testCase2;
    }

    public void setTestCase2(TestCase2Data testCase2) {
        this.testCase2 = testCase2;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TestCase1Data {
        private boolean currentPlayersLessThanOnline;

        public boolean isCurrentPlayersLessThanOnline() {
            return currentPlayersLessThanOnline;
        }

        public void setCurrentPlayersLessThanOnline(boolean currentPlayersLessThanOnline) {
            this.currentPlayersLessThanOnline = currentPlayersLessThanOnline;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class TestCase2Data {
        @JsonProperty("filterOsLocator")
        private String filterOsLocator;
        @JsonProperty("filterOs")
        private String filterOs;
        @JsonProperty("filterPlayersLocator")
        private String filterPlayersLocator;
        @JsonProperty("filterPlayers")
        private String filterPlayers;
        @JsonProperty("filterGenre")
        private String filterGenre;
        @JsonProperty("filterGenreLocator")
        private String filterGenreLocator;

        public String getFilterOs() { return filterOs; }
        public void setFilterOs(String filterOs) { this.filterOs = filterOs; }

        public String getFilterOsLocator() { return filterOsLocator; }
        public void setFilterOsLocator(String filterOsLocator) { this.filterOsLocator = filterOsLocator; }

        public String getFilterPlayers() { return filterPlayers; }
        public void setFilterPlayers(String filterPlayers) { this.filterPlayers = filterPlayers; }

        public String getFilterPlayersLocator() { return filterPlayersLocator; }
        public void setFilterPlayersLocator(String filterPlayersLocator) { this.filterPlayersLocator = filterPlayersLocator; }

        public String getFilterGenre() { return filterGenre; }
        public void setFilterGenre(String filterGenre) { this.filterGenre = filterGenre; }

        public String getFilterGenreLocator() { return filterGenreLocator; }
        public void setFilterGenreLocator(String filterGenreLocator) { this.filterGenreLocator = filterGenreLocator; }

    }

}