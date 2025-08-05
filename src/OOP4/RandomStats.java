package OOP4;/*
Author: Azarya Silaen
 */

import OOP3.Formula;

import java.util.ArrayList;

public class RandomStats {
//Create two randomStats applications that generate
//500 random numbers between 0  and 9  and then display the number of occurrences of each number.
//The first version should use arrays
//The second version should use ArrayLists

    public static void main(String[] args) {
        int[] runner = new  int[1];
        randomStats1(runner);
        ArrayList <Integer> runnerList = new ArrayList();
        System.out.println();
        randomStats2(runnerList);
    }

    public static void randomStats1 (int[] test) {

       int[] occurrences = new int[10];

        System.out.println("Sample" + "\t" + "Occurrences");
        test = new int[500];

        for (int i = 0; i < test.length; i++) {
            test[i] = Formula.randomInt(0,9);
            occurrences[test[i]]++;
        }

        for (int i = 0; i < 10; i++) {
            System.out.println(i + "\t" + "\t" + occurrences[i]);
        }

    }
    public static void randomStats2 (ArrayList<Integer> testList) {

        int[] occurrences = new int[10];

        System.out.println("Sample" + "\t" + "Occurrences");

        for (int i = 0; i < 500; i++) {
            testList.add(Formula.randomInt(0,9));
            occurrences[testList.get(i)]++;
        }

       for (int i = 0; i < 10; i++) {
           System.out.println(i + "\t" + "\t" + occurrences[i]);
       }

    }
}
