package Testing;/*
Author: Azarya Silaen
 */

public class Martingale {

    private double startInvest;
    private double finalInvest;
    private double totalBudget;
    private int frequencies;
    private double multiplier;

    public Martingale(double startInvest, double finalInvest, double totalBudget, int frequencies, double multiplier) {
        this.startInvest = startInvest;
        this.finalInvest = finalInvest;
        this.totalBudget = totalBudget;
        this.frequencies = frequencies;
        this.multiplier = multiplier;
    }

    public static double calculateStarting (double totalBudget, int frequencies, double multiplier) {
       double totalX = 1;
        int counter = 1;
        while (counter <= frequencies) {
            totalX += (Math.pow(multiplier,counter));
            counter++;
        }
        return totalBudget/totalX;
    }

    public static double calculateFinal (double totalBudget, int frequencies, double multiplier) {
       double starting = calculateStarting(totalBudget,frequencies,multiplier);
       return starting*Math.pow(multiplier,frequencies);
    }

    public static double calculateFinal ( int frequencies, double startInvest, double multiplier) {
        return startInvest*Math.pow(multiplier,frequencies);
    }

    public static void main(String[] args) {
        System.out.println(calculateStarting(10000,10,1.5));
    }
}
