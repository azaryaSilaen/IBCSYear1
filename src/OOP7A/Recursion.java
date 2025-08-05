package OOP7A;/*
Author: Azarya Silaen
 */

public class Recursion {

    private static int total = 0;

    public static void main(String[] args) {
        System.out.println(sumDigits(100));
        System.out.println(factorial(3
        ));


    }

    public static int sum(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + sum(n - 1);

    }

    public static long sumDigits(long n) {

        if (n < 10) {
           return n;
        }
        else {
            return n%10 + sumDigits(n/10);
        }
    }

    public static int factorial(int n)
    {
       if (n == 1) {
           return 1;
       }
       else {
           return n*factorial(n-1);
       }
    }


}
