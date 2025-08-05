package OOP7A;/*
Author: Azarya Silaen
 */

import Testing.Congklak;

import java.util.Scanner;

public class Runner {
    public static void main(String[] args) throws InterruptedException {
        Scanner kb = new Scanner(System.in);
        Congklak.randomGame();
        System.out.println("Which hole to start? (0-6)");
        int hole = kb.nextInt();
        Congklak game = new Congklak(hole);
        //CLassList
        /*
        ClassList JIS = new ClassList(5);

        for (int i = 0; i < 5; i++) {
            System.out.println("What's your name?");
            String name = kb.nextLine();
            System.out.println("WHat's your GPA?");
            double gpa = kb.nextDouble();
            JIS.addStudent(name,gpa);
        }
        System.out.println(JIS.classAverage());
        System.out.println(JIS.highestGPA());

         */

    }
}
