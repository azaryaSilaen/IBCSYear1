package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class NumberOrder {

    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.print("first number: ");
        int first = kb.nextInt();
        System.out.print("second number: ");
        int second = kb.nextInt();

        boolean one = first<second;
        boolean two = first == second;
        boolean three = first > second;
        System.out.println(first);
        System.out.println(second);
        System.out.println(three);

    }
}
