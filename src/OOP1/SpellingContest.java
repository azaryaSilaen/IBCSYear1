package OOP1;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class SpellingContest {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        //Enter contestant 1 name: Robyn
        //Enter past score 1: 234
        //Enter past score 2: 250
        //
        //Enter contestant 2 name: Lucy
        //Enter past score 1: 255
        //Enter past score 2: 240
        //
        //Contestants:
        //Robyn (average score: 242)
        //Lucy (average score:247.5)
        //Should Robyn start before Lucy? false

        System.out.print("Enter contestant 1 name: ");
        String name1 = kb.nextLine();
        System.out.print("Enter past score 1: ");
        int pastScore1 = kb.nextInt();
        System.out.print("Enter past score 2: ");
        int pastScore2 = kb.nextInt();
        System.out.println();
        kb.nextLine();
        System.out.print("Enter contestant 2 name: ");
        String name2 = kb.nextLine();
        System.out.print("Enter past score 1: ");
        int past2Score1 = kb.nextInt();
        System.out.print("Enter past score 2: ");
        int past2Score2 = kb.nextInt();
        System.out.println();
        System.out.println("Contestants: ");
        System.out.println(name1 + " (average score: " + String.valueOf((pastScore1+pastScore2)/2.) + ")");
        System.out.println(name2 + " (average score: " + String.valueOf((past2Score1+past2Score2)/2.) + ")");
        System.out.print("Should " + name1 + " start before " + name2 + "?");

        if (name1.compareTo(name2) <= 0) {
            System.out.println(" true");
        }
        else {
            System.out.println(" false");
        }
    }
}
