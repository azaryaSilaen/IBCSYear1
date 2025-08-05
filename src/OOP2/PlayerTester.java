package OOP2;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class PlayerTester {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        System.out.println("Player 1:");
        System.out.print("Enter your name: ");
        String name = kb.nextLine();
        System.out.print("Enter length of ship 1: ");
        int length = kb.nextInt();
        Ship s1 = new Ship(length);
        System.out.print("Enter length of ship 2: ");
        length = kb.nextInt();
        Ship s2 = new Ship(length);
        System.out.print("Enter length of ship 3: ");
        length = kb.nextInt();
        Ship s3 = new Ship(length);
        Player p1 = new Player(name,s1,s2,s3);
        if (p1.success) {

        }
        kb.nextLine();
        System.out.println(p1);

        System.out.println("");
        System.out.println("Player 2:");
        System.out.print("Enter your name: ");
        name = kb.nextLine();
        Player p2 = new Player(name);

        System.out.println("Adding random ships");
        int randomLength = (int)(Math.random()*5)+1;
        s1 = new Ship(randomLength);
        p2.addShip1(s1);
        randomLength = (int)(Math.random()*5)+1;
        s1 = new Ship(randomLength);
        p2.addShip2(s1);
        randomLength = (int)(Math.random()*5)+1;
        s1 = new Ship(randomLength);
        p2.addShip3(s1);
        System.out.println(p2);
    }
}
