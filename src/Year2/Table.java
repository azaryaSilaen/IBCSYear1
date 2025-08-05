package Year2;/*
Author: Azarya Silaen
 */

import OOP3.Randomizer;

public class Table {
    int[][] seats;

    public Table(int row, int col) {
        this.seats = new int[row][col];
    }

    /**
     *
     */
    public void fillSeats() {
        for (int row = 0; row < seats.length; row++) {
            for (int col = 0; col < seats[row].length; col++) {
                seats[row][col] = Randomizer.Int(1, 9);
            }
        }
    }

    public void printSeats() {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void printRowSum() {
        for (int i = 0; i < seats.length; i++) {
            int sum = 0;
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
                sum += seats[i][j];
            }
            System.out.print("|" + sum);
            System.out.println();
        }
    }

    public void printColSum() {
        printSeats();

        for (int i = 0; i < seats.length; i++) {
            int sum = 0;
            for (int j = 0; j < seats[i].length; j++) {
                sum += seats[j][i];
            }
            System.out.print(sum + " ");
        }

    }

    public void printDiagonal() {
        printSeats();
        int sum = 0;
        for (int i = 0; i < seats.length; i++) {
            sum += seats[i][i];
        }
        System.out.print(sum + " and ");

        for (int i = 0; i < seats.length; i++) {
            sum += seats[i][seats.length - 1 - i];
        }
        System.out.print(sum);
    }

    public void countPairOfAdjacentNums() {
        for (int i = 0; i < seats.length; i++) {
            int sum = 0;
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
                if (j > 0) {
                    if (seats[i][j - 1] == seats[i][j]) {
                        sum ++;
                    }
                }
            }
            System.out.print("|" + sum);
            System.out.println();
        }

    }
}

class Test20 {
    public static void main(String[] args) {
        Table t = new Table(5,5);
        t.fillSeats();
        System.out.println("row sum");
        t.printRowSum();
        System.out.println();
        System.out.println("column sum");
        t.printColSum();
        System.out.println();
        System.out.println();
        System.out.println("diagonal sum");
        t.printDiagonal();
        System.out.println();
        System.out.println();
        System.out.println("adjacent sum");
        t.countPairOfAdjacentNums();

    }
}
