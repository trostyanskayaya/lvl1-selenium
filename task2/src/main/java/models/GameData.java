package models;

import java.time.LocalDate;

public class GameData {
    private final String nameGame;
    private final LocalDate releaseDate;
    private final double price;

    public GameData(String nameGame, LocalDate releaseDate, double price) {
        this.nameGame = nameGame;
        this.releaseDate = releaseDate;
        this.price = price;
    }

    public String getName() {
        return nameGame;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public double getPrice() {
        return price;
    }
}
