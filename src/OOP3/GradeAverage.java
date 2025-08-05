package OOP3;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class GradeAverage {
    static Scanner kb = new Scanner(System.in);
    public static void main(String[] args) {
        gradeAverage(Formula.randomInt(1,7));
    }

    public static void gradeAverage() {
        double grade = 0;
        double sum = 0;
        int counter = -1;
        do {
            sum += grade;
            counter ++;
            System.out.print("Enter grade (0 to quit): ");
            grade = kb.nextDouble();

        }  while (grade > 0);
        System.out.println("Average is: " + sum/counter);
    }
    public static void gradeAverage(int totalGrade) {
        double grade;
        double sum = 0;
       for (int i = 1; i <= totalGrade; i++) {
            System.out.print("Enter grade " + i + ": ");
            grade = kb.nextDouble();
               sum += grade;

        }
        System.out.println("Average is: " + sum/totalGrade);
    }
    public static void gradeAverage2() {
        System.out.print(" How many grades will be entered: ");
        int totalGrade = kb.nextInt();
        double grade;
        double sum = 0;
        for (int i = 1; i <= totalGrade; i++) {
            System.out.print("Enter grade " + i + ": ");
            grade = kb.nextDouble();
            sum += grade;

        }
        System.out.println("Average is: " + sum/totalGrade);
    }




}
