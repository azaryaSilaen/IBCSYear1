package OOP4;/*
Author: Azarya Silaen
 */

import OOP3.Formula;

import java.util.ArrayList;

public class GeneratedNums {
    public static void main(String[] args) {
        int[] runner = new int[101];
        generatedNums1(runner);
        ArrayList<Integer> runnerList = new ArrayList<>();
        for (int i = 0; i < 101; i++) {
            runnerList.add(i);
        }
        System.out.println();
        generatedNums2(runnerList);
    }

    public static void generatedNums1 (int[] test) {
        System.out.println("Index" + "\t" + "Generated numbers");
        for (int i = 0; i < test.length; i++) {
            int testerNum = i;
            int sum = 0;
            do {
                if (testerNum == i) {
                    sum+= testerNum;
                }
                sum += testerNum%10;
                testerNum/=10;

            } while (testerNum > 0);
            test[i] = sum;
            System.out.println(i + "\t" + "\t" + test[i]);
        }
    }
    public static void generatedNums2 (ArrayList <Integer> testList) {
        System.out.println("Index" + "\t" + "Generated numbers");
        for (int i = 0; i < testList.size(); i++) {
            int testerNum = i;
            int sum = 0;
            do {
                if (testerNum == i) {
                    sum+= testerNum;
                }
                sum += testerNum%10;
                testerNum/=10;

            } while (testerNum > 0);
            testList.set(i,sum);
            System.out.println(i + "\t" + "\t" + testList.get(i));
        }
    }

}
