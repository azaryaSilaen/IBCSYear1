package OOP4;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class Radio {

    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        double[] radios = new double[6];
        String[] names = new String[6];
        int counter;
        double min = Integer.MAX_VALUE;
        double max = Integer.MIN_VALUE;
        for (int i = 0; i < 6; i++) {
            System.out.println("input radio " + i);
            double freq = kb.nextDouble();
            radios[i] = freq;
            if (freq < min) {
                min = freq;
            }
            if (freq > max) {
                max = freq;
            }
        }
        System.out.println("range: " + (max-min));
        System.out.println("choose radio(1 - 6) : ");
        int choice = kb.nextInt();

        System.out.println("name: " + names[choice]);
        System.out.println("frequency: " + radios[choice]);

    }



}
