package OOP3;/*
Author: Azarya Silaen
 */

public class LetterGrade {
    public static void main(String[] args) {
        getLetterGrade(Formula.randomDouble(0,100));
    }
    public static void getLetterGrade (double grade) {
        if (grade >= 85) {
            System.out.println("A+");
        }
        else if (grade >= 75) {
            System.out.println("A");
        }
        else if (grade >= 65) {
            System.out.println("B");
        }
        else if (grade >= 55) {
            System.out.println("C");
        }
        else if (grade >= 45) {
            System.out.println("D");
        }
        else {
            System.out.println("F");
        }
    }
}
