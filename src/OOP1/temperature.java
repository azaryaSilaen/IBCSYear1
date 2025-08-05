package OOP1;

import java.util.Scanner;

/*
Author: Azarya Silaen
 */public class temperature {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        int celsius = kb.nextInt();

        double fahrenheit = celsius*9./5 + 32;

        System.out.println(celsius + " degrees C = " + String.format("%.2f", fahrenheit) + " degrees F");


    }
}
