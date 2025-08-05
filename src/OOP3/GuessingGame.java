package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class GuessingGame {
    //Enter min: 1
    //Enter max: 100
    //Secret number has been generated…

    public static void main(String[] args) throws InterruptedException {
        int num;
        int counter = 0;
        Scanner kb = new Scanner(System.in);
        Formula.timer(120,5);
        System.out.print("Enter min: ");
        int min = kb.nextInt();
        System.out.print("Enter max: ");
        int max = kb.nextInt();

        int secretNum = Formula.randomInt(min,max);
        System.out.println("Secret number has been generated…");

        do {
            System.out.print("Enter your guess: ");
            num = kb.nextInt();
            if (secretNum > num) {
                System.out.println("Your guess is too low!");
            }
            else if (secretNum < num){
                System.out.println("Your guess is too high!");
            }
            counter++;
        } while (num != secretNum);

        System.out.println("You guessed the secret number!");
        System.out.println("Secret number is " + secretNum );
        System.out.println("You made " + counter + " guesses");

    }
}
