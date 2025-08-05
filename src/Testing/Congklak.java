package Testing;/*
Author: Azarya Silaen
 */


import OOP3.For;
import OOP3.Formula;

import java.util.Scanner;

public class Congklak {

    public static void main(String[] args) throws InterruptedException {
        new Congklak(0);
    }

    Scanner kb = new Scanner(System.in);

    public static int[] starting() {
        int[] player = new int[15];

       for (int i = 0; i < 15; i++) {
           player[i] = 7;
        }
       player[7] = 0;
        return player;
    }

    public static void randomGame () throws InterruptedException {
        int[] board = starting();
        int start = Formula.randomInt(0,6);
        System.out.println("start on hole " + start);
        randomGameContinue(board, start, 0);
    }

    private static void randomGameContinue (int[] board, int start, int enemyScore) throws InterruptedException {

        if (start > 6) {
            System.out.println("error 404");
            return;
        }

        int position = start;
        boolean newHole = true;
        do {
            int seed = board[position];
            if (position != 7) {
                board[position] = 0;
            }
            System.out.print(0 + "(" + position + ")" + " ");
            for (int i = 0; i < seed; i++) {
                position++;
                if (position > 14) {
                    position = 0;
                }
                board[position]++;
                if (position == 7) {
                    System.out.print("\t" + " ");
                }
                //Thread.sleep(400);
                System.out.print(board[position] + "(" + position + ")" + " ");
                if (position == 7 & position != 0) {
                    System.out.println();
                }
                if (position == 14) {
                    System.out.println();
                    System.out.println();
                }
            }
            if (position == 7) {
                if (checkingEnd(board)) {
                    endScreen(board[7], enemyScore);
                    System.exit(0);
                }
                System.out.println("new hole - still your turn");

                int newStart;
                boolean canContinue;
                do {
                    canContinue = false;
                  newStart = Formula.randomInt(0,6);
                    if (newStart > 6 | board[newStart] == 0) {
                        canContinue = true;
                    }
                } while (canContinue);
                System.out.println("Start on "  + " hole " + newStart);
                System.out.println();
                randomGameContinue(board, newStart, enemyScore);
            }

            if (board[position] == 1) {
                if (checkingEnd(board)) {
                    endScreen( board[7], enemyScore);
                    System.exit(0);
                }
                System.out.println();
                System.out.println("changing turn");

                newHole = false;
                //last hole is empty - enemy's turn
                int [] enemyBoard = new int[15];
                for (int i = 0; i < 7; i++) {
                    enemyBoard[i] = board[i+8];
                }
                enemyBoard[7] = enemyScore;
                for (int i = 8; i < 15; i++) {
                    enemyBoard[i] = board[i-8];
                }

                int newStart;
                boolean canContinue;
                do {
                    canContinue = false;
                    newStart = Formula.randomInt(0,6);
                    //decision
                    if (newStart > 6 | enemyBoard[newStart] == 0) {
                        canContinue = true;
                    }
                } while (canContinue);
                System.out.println("Start on "  + " hole " + newStart);
                System.out.println();
                randomGameContinue(enemyBoard, newStart, board[7]);
            }
        } while (newHole);
    }

    public Congklak(int start) throws InterruptedException {
        int[] board = starting();
        new Congklak(board, start, 0);
    }

    public Congklak(int[] board, int start, int enemyScore) throws InterruptedException {

        if (start > 6) {
            System.out.println("error 404");
            return;
        }

        int position = start;
        boolean newHole = true;
        do {
            int seed = board[position];
            if (position != 7) {
                board[position] = 0;
            }
            System.out.print(0 + "(" + position + ")" + " ");
            for (int i = 0; i < seed; i++) {
                position++;
                if (position > 14) {
                    position = 0;
                }
                board[position]++;
                if (position == 7) {
                    System.out.print("\t" + " ");
                }
                //Thread.sleep(400);
                System.out.print(board[position] + "(" + position + ")" + " ");
                if (position == 7 & position != 0) {
                    System.out.println();
                }
                if (position == 14) {
                    System.out.println();
                    System.out.println();
                }
            }
            if (position == 7) {
                if (checkingEnd(board)) {
                    endScreen(board[7], enemyScore);
                    System.exit(0);
                }
                int newStart;
                boolean canContinue;
                do {
                    canContinue = false;
                    System.out.println();
                    System.out.println("Choice of possible holes below:");
                    for (int i = 0; i < 7; i++) {
                        if (board[i] != 0) {
                            System.out.print(board[i] + "(" + i + ")" + " ");
                        }
                    }
                    System.out.println();
                    System.out.println("choose new hole (from 0 to 6)");
                    newStart = kb.nextInt();
                    //decision
                    if (newStart > 6 | board[newStart] == 0) {
                        canContinue = true;
                        System.out.println("error 404");
                    }
                } while (canContinue);
                new Congklak(board, newStart, enemyScore);
            }

            if (board[position] == 1) {
                if (checkingEnd(board)) {
                    endScreen(board[7], enemyScore);
                    System.exit(0);
                }
                    System.out.println();
                System.out.println("Your turn is finished, it's enemy's turn now");
                newHole = false;
                //last hole is empty - enemy's turn
                int[] enemyBoard = new int[15];
                for (int i = 0; i < 7; i++) {
                    enemyBoard[i] = board[i + 8];
                }
                enemyBoard[7] = enemyScore;
                for (int i = 8; i < 15; i++) {
                    enemyBoard[i] = board[i - 8];
                }

                int newStart;
                boolean canContinue;
                do {
                    canContinue = false;
                    System.out.println();
                    System.out.println("Choice of possible holes below:");
                    for (int i = 0; i < 7; i++) {
                        if (enemyBoard[i] != 0) {
                            System.out.print(enemyBoard[i] + "(" + i + ")" + " ");
                        }
                    }
                    System.out.println();
                    System.out.println("choose new hole (from 0 to 6)");
                    newStart = kb.nextInt();
                    //decision
                    if (newStart > 6 | enemyBoard[newStart] == 0) {
                        canContinue = true;
                        System.out.println("error 404");
                    }
                } while (canContinue);
                new Congklak(enemyBoard, newStart, board[7]);
            }
        } while (newHole);
    }

    public static boolean checkingEnd(int[] board) {
        for (int i = 0; i < 7; i++) {
            if (board[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void endScreen( int score, int enemyScore) {
            System.out.println();
            System.out.println();
            System.out.println("GAME ENDED");
            System.out.println("Your score: " + score);
            System.out.println("Enemy Score: " + enemyScore);
            if (score == enemyScore) {
                System.out.println("ITS A TIE");
            }
            else if (score > enemyScore) {
                System.out.println("YOU WON! CONGRATULATIONS");
            }
            else {
                System.out.println("YOU LOST! WELL THAT SUCKS");
            }
        }

}

