package OOP2;/*
Author: Azarya Silaen
 */

import java.util.Objects;

public class Game {

    private PlayerEsport p1;
    private PlayerEsport p2;
    private int score1;
    private int score2;
    private String date;

    public Game() {

        this.p1 = null;
        this.p2 = null;
        this.score1 = 0;
        this.score2 = 0;
        this.date = "";
    }

    public Game(PlayerEsport p1, PlayerEsport p2, int score1, int score2, String date) {
        this.p1 = p1;
        this.p2 = p2;
        this.score1 = score1;
        this.score2 = score2;
        this.date = date;
    }

    public PlayerEsport getP1() {
        return p1;
    }

    public void setP1(PlayerEsport p1) {
        this.p1 = p1;
    }

    public PlayerEsport getP2() {
        return p2;
    }

    public void setP2(PlayerEsport p2) {
        this.p2 = p2;
    }

    public int getScore1() {
        return score1;
    }

    public void setScore1(int score1) {
        this.score1 = score1;
    }

    public int getScore2() {
        return score2;
    }

    public void setScore2(int score2) {
        this.score2 = score2;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Game{" +
                "p1=" + p1 +
                ", p2=" + p2 +
                ", score1=" + score1 +
                ", score2=" + score2 +
                ", date='" + date + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Game)) return false;
        Game game = (Game) o;
        return Objects.equals(p1, game.p1) && Objects.equals(p2, game.p2) && Objects.equals(date, game.date);
    }

}
