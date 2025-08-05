package OOP2;/*
Author: Azarya Silaen
 */

public class Player {
    private String name;
    private int score;
    private Ship ship1;
    private Ship ship2;
    private Ship ship3;
    public boolean success;
    private static int maxTotalLength = 10;

    public Player(String name, Ship ship1, Ship ship2, Ship ship3) {
        this.name = name;
        this.score = 0;
        this.ship1 = ship1;
        this.ship2 = ship2;
        this.ship3 = ship3;
        if (ship1.getLength() + ship2.getLength() + ship3.getLength() > maxTotalLength) {
            fail();
        }
        else {
            success = true;
        }
    }
    public Player(String name) {
        this.name = name;
        this.score = 0;
        this.ship1 = null;
        this.ship2 = null;
        this.ship3 = null;
    }

    public void fail () {
        this.name = null;
        this.score = 0;
        this.ship1 = null;
        this.ship2 = null;
        this.ship3 = null;
        success = false;
        System.out.println("Invalid length for ships");
    }
    public void addShip1 (Ship a) {
            ship1 = a;
    }

    @Override
    public String toString() {
        return "Player{" +
                "name = '" + name + '\'' +
                ", score = " + score +
                ", ship1 = " + ship1 +
                ", ship2 = " + ship2 +
                ", ship3 = " + ship3 +
                '}';
    }

    public void addShip2 (Ship a) {
        ship2 = a;
    }
    public void addShip3 (Ship a) {
        ship3 = a;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public Ship getShip1() {
        return ship1;
    }

    public void setShip1(Ship ship1) {
        this.ship1 = ship1;
    }

    public Ship getShip2() {
        return ship2;
    }

    public void setShip2(Ship ship2) {
        this.ship2 = ship2;
    }

    public Ship getShip3() {
        return ship3;
    }

    public void setShip3(Ship ship3) {
        this.ship3 = ship3;
    }


}
