package OOP1;

import java.util.Scanner;

/*
Author: Azarya Silaen
 */

public class user {

    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.print("Enter ID number: ");
        String id = kb.nextLine();
        System.out.print("Enter age: ");
        int age = kb.nextInt();
        System.out.print("Course name: ");
        kb.nextLine();
        String course = kb.nextLine();
        System.out.print("Enter your grade: ");
        double grade = kb.nextDouble();
        System.out.print("Did you pass? true/false");
        kb.nextLine();

        String pass = kb.nextLine();

        System.out.println();
        System.out.println("ID number: " + id );
        System.out.println("Age: " + age);
        System.out.println("Course name: " + course);
        System.out.println("Grade: " + grade);
        System.out.println("Pass/fail?: " + pass);
    }
}
