package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class GuessTheNumber {

    public static int getRandomNumber () {
        return (int) (Math.random() * (10 - 1 + 1) + 1);
    }

    public static boolean checkNums(int num1, int num2) {
        return num1 == num2;
    }

    public static void play(int numOfRounds) {
        boolean correct = false;
        int count = 0;
        Scanner kb = new Scanner(System.in);
        int secret = getRandomNumber();

        for (int i = 0; i < numOfRounds; i++) {
            System.out.print("Enter your guess: ");
            int guess = kb.nextInt();
            count++;
            if (checkNums(secret, guess)) {
                correct = true;
                break;
            }
        }
        if (correct) {
            System.out.println("You guessed it!");
            System.out.println();
        }
        else {
            System.out.println();
            System.out.println("Sorry, you ran out of rounds...");
        }
        System.out.println("The secret number is " + secret);
        System.out.println("Number of guesses made: " + count);


    }
}
