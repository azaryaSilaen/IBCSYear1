package OOP1;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class Average {
    public static void main(String[] args) {

        int sum = 0;
        Scanner kb = new Scanner(System.in);
        //Enter a three-digit integer: 345
        //Ones digit: 5
        //Current total: 5
        //
        //Tens digit: 4
        //Current total: 9
        //
        //Hundreds digit: 3
        //Sum of digits: 12

        System.out.print("Enter a three-digit integer: ");
        int num = kb.nextInt();
        int ones = num%10;
        int tens = num/10%10;
        int hundreds = num/100;
        System.out.println("Ones digit: " + ones);
        sum += ones;
        System.out.println("Current total: " + sum);
        System.out.println();
        System.out.println("Tens digit: " + tens);
        sum += tens;
        System.out.println("Current total: " + sum);
        System.out.println();
        System.out.println("Hundreds digit: " + hundreds);
        sum += hundreds;
        System.out.println("Current total: " + sum);

        System.out.println("Average: " + sum/3.);
        System.out.print("First and last are the same? ");
        if (ones == hundreds) {
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
}
