package OOP1;

import java.util.Scanner;
/*
Author: Azarya Silaen
 */
public class Sphere {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.println("Sphere");
        System.out.print("Enter radius: ");
        double radius = kb.nextDouble();
        System.out.print("Volume of sphere: " + String.format("%.2f",(Math.PI*Math.pow(radius, 3)*4/3)));

        System.out.println();
        System.out.println();
        System.out.println("Trapezoid");
        System.out.print("Enter base a: ");
        double a = kb.nextDouble();
        System.out.print("Enter base b: ");
        double b = kb.nextDouble();
        System.out.print("Enter height: ");
        double height = kb.nextDouble();
        System.out.println("Area of trapezoid: " + String.format("%.1f",((a+b)/2*height)));

    }
}
