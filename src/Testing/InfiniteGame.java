package Testing;/*
Author: Azarya Silaen
 */

import java.math.BigDecimal;

public class InfiniteGame {

    public static void main(String[] args) {
        int n = 4;
        System.out.println("total expected value until round 10 to the power of " + n);
        System.out.println("$" + totalExpVal(n));
    }

    public static BigDecimal roundExpVal (int round) {
        BigDecimal probability = BigDecimal.valueOf(2).pow(round);
        probability = BigDecimal.ONE.divide(probability);
        return BigDecimal.valueOf(1000).multiply(BigDecimal.valueOf(round-1)).multiply(probability);
    }

    public static BigDecimal differences (int smallRound, int bigRound) {
        return roundExpVal(bigRound).divide(roundExpVal(smallRound), 4);
    }

    public static BigDecimal totalExpVal(int n) {
        BigDecimal num;
        BigDecimal sum = BigDecimal.ZERO;
        BigDecimal probability = BigDecimal.valueOf(0.25);

        for (BigDecimal i = BigDecimal.ONE; i.compareTo(BigDecimal.valueOf(10).pow(n)) < 0; i = i.add(BigDecimal.valueOf(1))) {
            num = BigDecimal.valueOf(1000).multiply(i).multiply(probability);
            sum = sum.add(num);
            probability = probability.divide(BigDecimal.valueOf(2));
        }

       return sum;
    }
}
