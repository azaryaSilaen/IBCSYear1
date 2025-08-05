package OOP4;/*
Author: Azarya Silaen
 */

import java.util.ArrayList;
import java.util.Scanner;

public class MathGrade {

    public static ArrayList<Double> grade = new ArrayList<Double>();

    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        double quiz;
        double sum = 0;
        do {
            System.out.print("grade of quiz: ");
            quiz = kb.nextDouble();

            if (quiz == -1) {
            }
            else {
                System.out.print("grade of test: ");
                double test = kb.nextDouble();
                if (quiz != 0 && test != 0) {
                    if (test > quiz) {
                        addingTest(test);
                    }
                    else {
                        addingQuizAndTest(quiz, test);
                    }
                }
                else if (test != 0) {
                   addingTest(test);
                }
            }
            System.out.println();
        } while (quiz != -1);
        System.out.println("average: " + averageGrade());
        System.out.println();
       neededMinimumGradeAndTest();
    }

    public static void addingQuizAndTest(double quiz, double test) {
        grade.add(quiz*0.3+test*0.7);
    }
    public static void addingTest(double test) {
        grade.add(test);
    }
    public static double averageGrade() {
        double sum = 0;
        for (int i = 0; i < grade.size(); i++) {
            sum+= grade.get(i);
        }
        return sum/grade.size();
    }

    public static double averageGrade(ArrayList<Double> grade) {
        double sum = 0;
        for (int i = 0; i < grade.size(); i++) {
            sum+= grade.get(i);
        }
        return sum/grade.size();
    }

    public static void neededMinimumGradeAndTest() {
        ArrayList <Double> tempGrade = grade;
        double minimumGrade = 0;
        double range = 0;
        if (averageGrade(tempGrade) >= 90) {
            System.out.println("Minimum scores to maintain A*: ");
            do {
                range = (averageGrade(tempGrade) - 90) * (tempGrade.size()+1);
                minimumGrade = averageGrade(tempGrade) - range;
                System.out.print("test " + (tempGrade.size()+1) + " : ");

                if (minimumGrade >= 0) {
                    System.out.println(minimumGrade);
                }
                else {
                    System.out.println(0);
                    tempGrade.add(0.0);
                }

            } while (minimumGrade < 0);
        }
        else {
            System.out.println("Minimum scores to achieve A*: ");
            do {
                range = (90-averageGrade(tempGrade))*(tempGrade.size()+1);
                minimumGrade = averageGrade(tempGrade) + range;
                System.out.print("test " + (tempGrade.size()+1) + " : ");

                if (minimumGrade <= 100) {
                    System.out.println(minimumGrade);
                }
                else {
                    System.out.println(100);
                    tempGrade.add(100.0);
                }
            } while (minimumGrade > 100);
        }

    }
}
