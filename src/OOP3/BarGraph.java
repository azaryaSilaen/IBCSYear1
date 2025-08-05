package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class BarGraph {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.println("run:");
        System.out.print("Enter a minimum number: ");
        int min = kb.nextInt();
        System.out.print("Enter a maximum number: ");
        int max = kb.nextInt();
        System.out.print("Enter number of random integers to generate: ");
        int num = kb.nextInt();
        int [] randomNum = new int[num];
        System.out.println();
        System.out.print("Random Numbers: ");
        for (int i = 0; i < num; i++) {
            randomNum[i] = Formula.randomInt(min,max);
            System.out.print(randomNum[i] + ", ");
        }
        for (int i = 0; i < num; i++) {
            System.out.println();
            for (int j = 0; j < randomNum[i]; j++) {
                System.out.print("|");
            }
        }
    }
}
