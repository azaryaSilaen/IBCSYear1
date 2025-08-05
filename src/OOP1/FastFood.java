package OOP1;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class FastFood {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.print("Burgers: ");
        int burgers = kb.nextInt();
        System.out.print("Fries: ");
        int fries = kb.nextInt();
        System.out.print("Sodas: ");
        int sodas = kb.nextInt();

        int total = (burgers*80000) + (fries*18000) + (sodas*9000);
        System.out.println("Total before tax: " + total);
        System.out.println("Total w/tax: " + total*1.19);
        System.out.print("Split bill between? ");
        int split = kb.nextInt();
        System.out.println("Total per person: " + total*1.19/split);
    }
}
