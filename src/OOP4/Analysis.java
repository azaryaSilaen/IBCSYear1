package OOP4;/*
Author: Azarya Silaen
 */

import OOP3.Formula;

import java.util.ArrayList;
import java.util.Scanner;

public class Analysis {

    static Scanner kb = new Scanner(System.in);
    //Create two analysis applications that  prompt the user for numbers in the range 1  through  50,   terminated by a sentinel,  and then performs  the following analysis on the numbers :
    //
    //Determine the average number
    //Determine the maximum number
    //Determine the range  (maximum - minimum)
    //Determine the median  (the number that occurs the most often)
    //Displays a bar graph called a histogram that shows the numbers in each five unit  range (1-5, 6-10, 11-15, etc.)
    //Create one version with arrays
    //Create another version with arrayLists
    //
    //The histogram may look similar to:
    //
    //1  -  5 : **
    //6  - 10 : *****
    //11 - 15 : ******
    //16 - 20 : ***
    //21 - 25 : *****
    //etc.

    public static void main(String[] args) {
        int[] runner = new  int[1];
        analysis1(runner);
        ArrayList<Integer> runnerList = new ArrayList();
        System.out.println();
        analysis2(runnerList);
    }

    public static void analysis1 (int[] test) {

        int[] occurrences = new int[51];
        int[] histogram = new int[10];
        int answer = 1;
        int counter = 0;
        int min = 0;
        int max = 0;
        int sum = 0;
        do {
            System.out.println("put a number in the range 1 to 50 (0 to exit)");
            answer = kb.nextInt();
            if (answer > 0 & answer <= 50) {
                test = new int[counter + 1];
                test[counter] = answer;
                sum += answer;
                if (answer < min) {
                    min = answer;
                }
                if (answer > max) {
                    max = answer;
                }
                occurrences[answer]++;
                histogram[(answer - 1) / 5]++;
                counter++;
            }
            else if (answer != 0) {
                System.out.println("error, please try again");
            }
        } while (answer != 0);
        System.out.println("average number: " + sum/test.length);
        System.out.println("maximum number: " + max);
        System.out.println("Range: " + (max-min));

        int mostOcc = 0;
        int indexOcc = 0;
        for (int i = 1; i < occurrences.length; i++) {
            if (occurrences[i] > mostOcc) {
                mostOcc = occurrences[i];
                indexOcc = i;
            }
        }
        System.out.println("mode: " + indexOcc);
        for (int i = 0; i < histogram.length; i++) {
            System.out.print((i*5+1) + " - " + (i*5+5) + " : ");
            for (int j = 0; j < histogram[i]; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void analysis2 (ArrayList<Integer> testList) {

        int[] occurrences = new int[51];
        int[] histogram = new int[10];
        int answer = 0;
        int counter = 0;
        int min = 0;
        int max = 0;
        int sum = 0;
        do {
        System.out.println("put a number in the range 1 to 50 (0 to exit)");
        answer = kb.nextInt();
        if (answer > 0 & answer <= 50) {
            testList.add(answer);
            sum += answer;
            if (answer < min) {
                min = answer;
            }
            if (answer > max) {
                max = answer;
            }
            occurrences[answer]++;
            histogram[(answer - 1) / 5]++;
        }
        else if (answer != 0) {
            System.out.println("error, please try again");
        }
    } while (answer != 0);
        System.out.println("average number: " + sum/testList.size());
        System.out.println("maximum number: " + max);
        System.out.println("Range: " + (max-min));

        int mostOcc = 0;
        int indexOcc = 0;
        for (int i = 1; i < occurrences.length; i++) {
            if (occurrences[i] > mostOcc) {
                mostOcc = occurrences[i];
                indexOcc = i;
            }
        }
        System.out.println("mode: " + indexOcc);
        for (int i = 0; i < histogram.length; i++) {
            System.out.print((i*5+1) + " - " + (i*5+5) + " : ");
            for (int j = 0; j < histogram[i]; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
