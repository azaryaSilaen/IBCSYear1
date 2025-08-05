package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

import static jdk.internal.org.jline.utils.AttributedStyle.RED;
import static jdk.internal.org.jline.utils.AttributedStyle.WHITE;
import static org.fusesource.jansi.Ansi.ansi;

public class While {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        int num;
        int sum = 0;
        int count = 0;

        do {
            System.out.println(ansi().eraseScreen().fg(WHITE).a("Enter a number from 1-10 (0 to exit)"));
            num = kb.nextInt();

            if (num == 5 ) {
                count++;
            }
            if (num == 5 || num > 10 || num < 1) {

            }
            else {
                sum += num;
            }
            if (num > 10 || num < 0) {
                System.out.println(ansi().eraseScreen().fg(RED).a("Error: Enter only numbers from 1-10\n"));
            }

        } while (num != 0);

        System.out.println(ansi().eraseScreen().fg(WHITE).a("You entered " + count + " times the number 5"));
        System.out.println(ansi().eraseScreen().fg(WHITE).a("The total is: " + sum));
    }
}
