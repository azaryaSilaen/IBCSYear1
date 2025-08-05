package OOP2;/*
Author: Azarya Silaen
 */

import OOP3.Randomizer;

import java.util.Scanner;

public class LocationTester {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);
        int row = Randomizer.Int(1,10);
        int column = Randomizer.Int(1,10);
        int status = 0;

        System.out.println("is there a ship? (true or false)");
        boolean hasShip = kb.nextBoolean();

        if (hasShip) {
            status = 1;
        }
        else {
            status = 2;
        }

        Location p1 = new Location( row, column, status, hasShip);


    }
}
