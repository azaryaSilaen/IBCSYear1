package OOP1;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class Traveller {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.print("Initial Position: ");
        int initial = kb.nextInt();
        int finalPosition = initial;
        int total = 0;

        for (int i = 1; i<=5; i++) {
            System.out.print("movement " + i + ": ");
            int movement = kb.nextInt();
            finalPosition += movement;
            if (movement < 0) {
                movement *= -1;
            }
            total += movement;
        }
        System.out.println("final position: " + finalPosition);
        System.out.println("total steps: " + total);
    }
}
