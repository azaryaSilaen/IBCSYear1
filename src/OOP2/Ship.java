package OOP2;/*
Author: Azarya Silaen
 */

public class Ship {
    // Instance variables
    private int row;
    private int col;
    private int length;
    private int direction;

    // Constructor. Create a ship and set the length. default direction, row and col set to -1
    public Ship(int length) {
        this.length = length;
        this.row = -1;
        this.col = -1;
        this.direction = -1;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getLength() {
        return length;
    }

    public int getDirection() {
        return direction;
    }

    // Set the location of the ship (row and col)
    public void setLocation(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // Set the direction of the ship
    public void setDirection(int direction) {
        this.direction = direction;
    }

    public boolean isLocationSet() {
        return row != -1 | col != -1;
    }

    public boolean isDirectionSet() {
        return direction != -1;
    }

    @Override
    public String toString() {
        return "Ship{" +
                "length=" + length +
                '}';
    }
}


