package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class Sweet {
    public static void main(String[] args) {

        System.out.println(evenlySpaced(7,1,11));

        Scanner kb = new Scanner(System.in);
        System.out.println("What do you want to drink?");
        String drink = kb.nextLine();
        System.out.println("How many teaspoons of sugar do you want?");
        int sugar = kb.nextInt();
        System.out.println("Confirming your order. You wanted: ");
        System.out.print(drink);
        if (sugar > 0) {
            System.out.println(" with sugar");
        }

    }

    public static boolean evenlySpaced(int a, int b, int c) {

        //azarya
      if (Math.abs(a-b) == Math.abs(b-c)) {
          return true;
      }
      else if (Math.abs(a-b) == 2*Math.abs(b-c)) {
          return true;
      }
      else if (2*Math.abs(a-b) == Math.abs(b-c)) {
          return true;
      }
      else {
          return false;
      }

      /*
      if (a%b == b%c)
      if (a < b & a < c) {
          int small = a;
      }
      else if (b < a & b < c) {
          int small = b;
      }
      else if (c < a & c < b) {

      }

       */


    }

}
