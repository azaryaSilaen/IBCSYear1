package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class DivisibleBy {
    public static void main(String[] args) {
        int div2 = 0;
        int div3 = 0;
        int neither = 0;

        Scanner kb = new Scanner(System.in);

        System.out.println("run:");
        System.out.print("Enter a minimum number: ");
        int min = kb.nextInt();
        System.out.print("Enter a maximum number: ");
        int max = kb.nextInt();
        System.out.print("Enter number of random integers to generate: ");
        int num = kb.nextInt();
        System.out.println();
        System.out.print("Random Numbers: ");
        for (int i = 0; i < num; i++) {
            int randomNum = Formula.randomInt(min,max);
            System.out.println(randomNum);
            if (randomNum % 2 == 0 & randomNum % 3 == 0) {

            }
            else if (randomNum % 2 == 0) {
                div2++;
            }
            else if (randomNum % 3 == 0) {
                div3++;
            }
            else {
                neither++;
            }
        }
        System.out.println("Divisible by 2: " + div2);
        System.out.println("Divisible by 3: " + div3);
        System.out.println("neither: " + neither);
    }
    
}