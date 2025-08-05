package OOP3;/*
Author: Azarya Silaen
 */

public class milkFinder {
    public static void main(String[] args) {

        for (int i = 5; i <= 10000000; i++) {
            int min = 1;
            int max = i;
            boolean[] drink = new boolean[max + 1];
            int random = Formula.randomInt(min, max);
            drink[random] = true;
            int count = 0;

            System.out.println("the secret milk is: " + random);
            do {

                if (min >= max * 2 / 3) {
                    count++;
                    for (int j = min; j <= (max - min) * 2 / 3 + min; j++) {
                        if (drink[j]) {
                            max = (max - min) * 2 / 3 + min;
                        } else {
                            min = (max - min) * 2 / 3 + min;

                        }
                    }
                } else {
                    count++;
                    for (int k = min; k <= max * 2 / 3; k++) {
                        if (drink[k]) {
                            min = 1;
                            max = max * 2 / 3;
                            break;
                        } else {
                            min = max * 2 / 3;

                        }
                    }
                }
            } while (max > 3 && max - min > 3);
            System.out.println(count);
        }
    }

    public void loopBalance () {

    }
}
