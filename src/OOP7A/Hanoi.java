package OOP7A;/*
Author: Azarya Silaen
 */

    public class Hanoi {
        public static void main(String[] args) {
            moveDisks(3,"A","C","B",true);
        }

        public static void moveDisks(int n, String from, String to, String extra, boolean print){
            if (n == 1 & print) {
                System.out.println("move disk " + n + " From " + from + " To " + to);
            }
            else {
                moveDisks(n-1, from, extra, to, true);
                System.out.println("move disk " + n + " From " + from + " To " + to);
                moveDisks(n-1, extra, to, from, true);
            }

        }
    }

