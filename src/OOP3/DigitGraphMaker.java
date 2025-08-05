package OOP3;/*
Author: Azarya Silaen
 */

public class DigitGraphMaker {
    /**
     * Returns true if the number is divisible by each digit in the number
     * Precondition: number > 9
     * is a single-digit integer.
     */
    public boolean isSelfDivisor (int num) {
        /* YOUR CODE STARTS HERE */
        int test = num;
        do {

            try {
                if (num%(test%10) != 0) {
                    return false;
                }
            } catch (Exception e) {
                return false;
            }

            test/=10;
        } while (test>0);
        return true;
    }
    /**
     * Prints a line of of characters c that corresponds to each digit in num
     * if num is a self-divisor
     * Prints a line of characters c that corresponds to the difference
     * between the first and last digit of num if num is NOT a self-divisor
     * Precondition: num > 9, c is any character String
     */
    public void graphDigits(int num, String c) {
        /* YOUR CODE STARTS HERE */
        if (!isSelfDivisor(num)) {
            int difference = (num%10) - (num%100/10);

            for (int i = 0; i < difference; i ++) {
                System.out.print(c);
            }
        }
        else {
            for (int i = 0; i > -1; i++) {
                for (int j = 0; j < num % 10; j++) {
                    System.out.print(c);
                }
                System.out.println();
                num/=10;
                if (num <= 0) {
                    break;
                }
            }
        }
    }
}
