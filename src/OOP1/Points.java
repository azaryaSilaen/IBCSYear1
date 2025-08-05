package OOP1;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class Points {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);


        System.out.print("Wins: ");
        int wins = kb.nextInt();
        System.out.print("Draws: ");
        int draws = kb.nextInt();
        System.out.print("Losses: ");
        kb.nextInt();

        System.out.println("Total Points: " + (wins*3+draws));

    }
}
