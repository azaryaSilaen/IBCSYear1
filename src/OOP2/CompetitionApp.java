package OOP2;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class CompetitionApp {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);
        System.out.print("Enter the date: ");
        String date = kb.nextLine();

        System.out.print("Enter Player 1 name: ");
        String p1Name = kb.nextLine();
        System.out.print("Enter Player 1 id: ");
        String p1Id = kb.nextLine();
        System.out.print("Enter Player 1 age: ");
        int p1Age = kb.nextInt();
        System.out.print("Enter Player 1 avScore: ");
        double p1Av = kb.nextDouble();
        System.out.print("Enter Player 1 rank: ");
        int p1Rank = kb.nextInt();
        System.out.print("Enter Player 1 total games: ");
        int p1Games = kb.nextInt();
        PlayerEsport p1 = new PlayerEsport(p1Name, p1Id, p1Av, p1Rank, p1Age, p1Games);

        System.out.print("Enter Player 2 name: ");
        String p2Name = kb.nextLine();
        System.out.print("Enter Player 2 id: ");
        String p2Id = kb.nextLine();
        System.out.print("Enter Player 2 age: ");
        int p2Age = kb.nextInt();
        System.out.print("Enter Player 2 avScore: ");
        double p2Av = kb.nextDouble();
        System.out.print("Enter Player 2 rank: ");
        int p2Rank = kb.nextInt();
        System.out.print("Enter Player 2 total games: ");
        int p2Games = kb.nextInt();
        PlayerEsport p2 = new PlayerEsport(p2Name, p2Id, p2Av, p2Rank, p2Age, p2Games);


    }
}
