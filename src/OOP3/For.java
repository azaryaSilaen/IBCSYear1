package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class For {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        int countLow = 0;
        int countHigh = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("Enter score No. " + i + " :");
            int score = kb.nextInt();

            if (score < 0) {
                break;
            }
            else if (score < 50) {
                 countLow++;
            }
            else {
                countHigh++;
            }
        }
        System.out.println("You entered " + countHigh + " values above or equal to 50");
        System.out.println("You entered " + countLow + " values below 50");
    }
}
