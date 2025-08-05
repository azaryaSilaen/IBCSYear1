package OOP7A;/*
Author: Azarya Silaen
 */

public class GuessingGame {
    private int nums[];

    public GuessingGame(int n) {
        nums = new int[n];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = (int)(Math.random()*50) + 1;
        }
    }

    public int guessAll(int guessNum) {
        int counter = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == guessNum) {
                counter++;
            }
        }
        return counter;
    }

    public int countBigger(int big) {
        int counter = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > big) {
                counter++;
            }
        }
        return counter;
    }

    public int[] cleanArray() {
        int counter = 0;
        int[] clean = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            boolean clear = true;
            for (int j = 0; j < clean.length; j++) {
                if (nums[i] != clean[j]) {
                   clear = false;
                   break;
                }
            }
            if (clear) {
                clean[counter] = nums[i];
            }
            counter++;
    }
        int[] finalClean = new int[counter+1];
        for (int i = 0; i <= counter; i++) {
            finalClean[i] = clean[i];
        }
       return finalClean;
    }

    public int guess(int guessNum) {

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == guessNum) {
               return i;
            }
        }
        return -1;
    }

}


