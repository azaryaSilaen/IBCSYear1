package OOP2;/*
Author: Azarya Silaen
 */

public class Location {
    private int row;
    private int column;
    private int status;
    private boolean hasShip;

    // Location constructor.
    public Location(int row, int col, int status, boolean hasShip) {
        this.row = row;
        this.column = col;
        this.status = status;
        this.hasShip = hasShip;

    }
}