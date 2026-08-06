package models;

public class TestCase2Data {
    private Filters filters;

    public Filters getFilters() {
        return filters;
    }

    public static class Filters {
        private String os;
        private String players;
        private String genre;

        public String getOs() {
            return os;
        }

        public String getPlayers() {
            return players;
        }

        public String getGenre() {
            return genre;
        }
    }
}
