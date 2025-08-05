package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

import static jdk.internal.org.jline.utils.AttributedStyle.*;
import static org.fusesource.jansi.Ansi.ansi;

public class NumberRounds {
    public static void main(String[] args) {
        int num;
        int sum;
        int maximum = 0;
        Scanner kb = new Scanner(System.in);

        System.out.print("Enter a number terminator: ");
        int terminator = kb.nextInt();
        System.out.print("Enter number of rounds: ");
        int rounds = kb.nextInt();

        for (int i = 1; i <= rounds; i++) {
            System.out.println();
            System.out.print(ansi().eraseScreen().fg(BLUE).a(i) + " ");
            sum = 0;
            maximum = 0;
            do {
                num = Formula.randomInt(1,9);
                if (num == terminator) {
                    System.out.print(ansi().eraseScreen().fg(GREEN).a(num) + " ");
                }
                else {
                    System.out.print(ansi().eraseScreen().fg(YELLOW).a(num) + " ");
                }
                 sum += num;
                 if (num > maximum) {
                     maximum = num;
                 }

            } while (num != terminator);
            System.out.print(ansi().eraseScreen().fg(BLACK).a(sum));
            System.out.print(" " + ansi().eraseScreen().fg(GREEN).a(maximum));

        }
    }
}
