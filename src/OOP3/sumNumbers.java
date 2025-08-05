package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class sumNumbers {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        boolean continuous = false;
        int startDigit = 0;
        int sums = 0;
        int num = 0;

        //input
        System.out.println("run:");
        System.out.print("Enter a text: ");
        String text = kb.nextLine();

        //normal
        /*
        for (int i = 0; i < text.length(); i++) {
            if (Character.isDigit(text.charAt(i))) {
                sums += Integer.parseInt(text.substring(i, i + 1));
            }

        }

         */


        
        //extra
        //a1ma112ma
        for (int i = 0; i < text.length(); i++) {
            if (continuous & Character.isDigit(text.charAt(i))) {
                num = Integer.parseInt(text.substring(startDigit, i+1));
            }
            else if (Character.isDigit(text.charAt(i))) {
                num = Integer.parseInt(text.substring(i, i + 1));
                continuous = true;
                startDigit = i;
            }
            else {
                sums += num;
                continuous = false;
                num = 0;
            }

        }
        sums += num;

        //output
        System.out.println("Total: " + sums);
    }
}
