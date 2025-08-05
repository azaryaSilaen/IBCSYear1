package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class DiceRoll {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);


        int choice;

            System.out.println("Play - 1");
            System.out.println("Quit - 0");
            System.out.print("Enter your choice: ");
            choice = kb.nextInt();

            if (choice == 1) {
                System.out.println();

                int num1 = Formula.randomInt(1,6);
                int num2 = Formula.randomInt(1,6);
                int num3 = Formula.randomInt(1,6);

                System.out.println(num1 + " " + num2 + " " + num3);
                System.out.println();

                if (num1 == num2 & num2 == num3) {
                    System.out.println("Jackpot! You got 1000 points!");
                }
                else if (num1 == num2 | num1 == num3 | num2 == num3) {
                    System.out.println("You got 100 points!");
                }
                else {
                    System.out.println("better luck next time");
                }
            }
            else {
                System.out.println("bruh, why do you even run the program");
            }

    }
}
