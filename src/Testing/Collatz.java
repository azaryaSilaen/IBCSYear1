package Testing;/*
Author: Azarya Silaen
 */


import java.math.BigInteger;

public class Collatz {
  public static void main(String[] args) {
      BigInteger steps = BigInteger.ZERO;
      //BigInteger num =  new BigInteger("2");
      //BigInteger num =  BigInteger.valueOf(17).pow(129827).multiply(BigInteger.valueOf(13).pow(93751));
      BigInteger num =  (BigInteger.valueOf(2).pow(110503).subtract(BigInteger.ONE));

      //BigInteger maxNum = BigInteger.valueOf(13).pow(191722);
      BigInteger maxNum = num.add(new BigInteger("100"));

      //BigInteger maxSteps = new BigInteger("0");

      BigInteger variant = new BigInteger("5");

      solvedCollatz(num);
      //solvedCollatzVariant(num, maxNum, variant);

      //solved > has more than one loop
      //# > loops back to this number
      // 1x+1 (CAN'T be solved || proven to won't loop back - always leads back to 1)

      // 5x+1 (solved)
      //5, 13#, 26#, 33#, 52#, 66#, 83#, 104#, 166#, 208#, 416#

      // 7x+1 (solved)
      // 3, 6, 7, 9#(?), 10#(?)

      // 3x+1 (unsolved)
      //Current highest checked mersenne exponents: 1398269
      //digits: 420921
      //steps: 10103420

      //mersenne exponents checked so far (exponent, digits, steps) - only above 10,000 recorded
      // (1398269, 420921 , 10103420)
      // (1257787, , ) - missing
      // (859433, , ) - missing
      // (756839, 227832, 5486483)
      // (216091, 65050, ???)
      // (132049, 39751, ???)
      // (110503, 33265, 1482529)
      // (86243, 25962, 1158876)
      // (44497, 13395, 598067)
      // (23209, 6987, 312164)
      // (21701, 6533, 293161)
      // (19937, 6002, 265860)
      // (11213, 3376, 153505)

      //highest number checked: (2^1398269)+6
      //digits: 227832
      //steps: 5486483

  }

  public static void solvedCollatz (BigInteger num) {
      BigInteger steps = BigInteger.ZERO;
      BigInteger bigNum = num;

      do {
          if (bigNum.remainder(BigInteger.valueOf(2)).equals(BigInteger.ZERO)) {
              bigNum = bigNum.divide(BigInteger.valueOf(2));
          }
          else {
              bigNum = bigNum.multiply(BigInteger.valueOf(3));
              bigNum = bigNum.add(BigInteger.ONE);
          }
          steps = steps.add(BigInteger.ONE);

      } while (!bigNum.equals(BigInteger.ONE) & !bigNum.equals(num));
      System.out.println(num);
      System.out.println("steps: " + steps);

      if (bigNum.equals(num) && !bigNum.equals(BigInteger.ONE)) {
          System.out.println("we finally found it!");
      }

  }
    public static void solvedCollatz (BigInteger num, BigInteger maxNum) {
      BigInteger steps = BigInteger.ZERO;
      BigInteger bigNum;
        for (BigInteger x = num; x.compareTo(maxNum) < 0; x = x.add(BigInteger.valueOf(1))) {
            bigNum = x;
            do {
                if (bigNum.remainder(BigInteger.valueOf(2)).equals(BigInteger.ZERO)) {
                    bigNum = bigNum.divide(BigInteger.valueOf(2));
                }
                else {
                    bigNum = bigNum.multiply(BigInteger.valueOf(3));
                    bigNum = bigNum.add(BigInteger.ONE);
                }
                steps = steps.add(BigInteger.ONE);

            } while (!bigNum.equals(BigInteger.ONE) & !bigNum.equals(x));
            System.out.println(x);
            System.out.println("steps: " + steps);

            if (bigNum.equals(x) && !bigNum.equals(BigInteger.ONE)) {
                System.out.println("we finally found it!");
                break;
            }
            steps = BigInteger.ZERO;
        }
    }

    public static void solvedCollatzVariant (BigInteger num, BigInteger variant) {
        BigInteger steps = BigInteger.ZERO;
        BigInteger bigNum = num;

        do {
            if (bigNum.remainder(BigInteger.valueOf(2)).equals(BigInteger.ZERO)) {
                bigNum = bigNum.divide(BigInteger.valueOf(2));
            }
            else {
                bigNum = bigNum.multiply(variant);
                bigNum = bigNum.add(BigInteger.ONE);
            }
            steps = steps.add(BigInteger.ONE);

        } while (!bigNum.equals(BigInteger.ONE) & !bigNum.equals(num));
        System.out.println(num);
        System.out.println("steps: " + steps);

        if (bigNum.equals(num) && !bigNum.equals(BigInteger.ONE)) {
            System.out.println("we finally found it!");
        }

    }

    public static void solvedCollatzVariant (BigInteger num, BigInteger maxNum, BigInteger variant) {
        BigInteger steps = BigInteger.ZERO;
        BigInteger bigNum;
        for (BigInteger x = num; x.compareTo(maxNum) < 0; x = x.add(BigInteger.valueOf(1))) {
            bigNum = x;
            do {
                if (bigNum.remainder(BigInteger.valueOf(2)).equals(BigInteger.ZERO)) {
                    bigNum = bigNum.divide(BigInteger.valueOf(2));
                }
                else {
                    bigNum = bigNum.multiply(variant);
                    bigNum = bigNum.add(BigInteger.ONE);
                }
                steps = steps.add(BigInteger.ONE);

            } while (!bigNum.equals(BigInteger.ONE) & !bigNum.equals(x));
            System.out.println(x);
            System.out.println("steps: " + steps);

            if (bigNum.equals(x) && !bigNum.equals(BigInteger.ONE)) {
                System.out.println("we finally found it!");
                break;
            }
            steps = BigInteger.ZERO;
        }
    }

    }
