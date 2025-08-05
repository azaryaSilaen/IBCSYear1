package OOP1;

import java.util.Scanner;

/*
Author: Azarya Silaen
 */public class age {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.print("Age: ");
        int age = kb.nextInt();
        System.out.print("Current year: ");
        int year = kb.nextInt();
        kb.nextLine();
        System.out.print("Name: ");
        String name = kb.nextLine();

        int birth = year-age;
        System.out.println("Hello " + name);
        System.out.println("Year of birth: " + birth);
        System.out.println("You will be 25 on: " + (birth+25));
        System.out.println("You will be 50 on: " + (birth+50));
        System.out.println("You will be 75 on: " + (birth+75));
    }
}
