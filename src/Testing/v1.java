package Testing;/*
Author: Azarya Silaen
 */

public class v1 {
    //given a total number of items to distribute
    //determine the minimum number of boxes
    public static void main(String[] args) {
        minBox(42, 20, 8);
    }
    public static void minBox (int items, int bigSpace, int smallSpace) {
        int org = items;
        int bigBox = 0;
        int smallBox = 0;
        //org / smallSpace
               while (org > smallSpace) {
                   bigBox++;
                   org -=bigSpace;
           }

               while (org > 0) {
                   smallBox++;
                   org -=smallSpace;
               }
        System.out.println(items + " items: " + bigBox + " Big Box + " + smallBox + " Small Box" );
               distributionBox(items, bigBox, smallBox, bigSpace, smallSpace);
    }

    public static void distributionBox (int items, int bigBox, int smallBox, int bigSpace, int smallSpace) {

        int distribution = items/(bigBox+smallBox);
        int counter = 1;
       while (distribution > smallSpace & smallBox > 0) {
           items-= smallSpace;
           smallBox--;
           System.out.println("small box " + counter + " : " + smallSpace);
           distribution = items/(bigBox+smallBox);
       }
       if (items > 0) {
           for (int i = 1; i <= bigBox; i++) {
               if ((items-distribution) < distribution) {
                   System.out.println("big box " + i + " : " + (distribution+(items-distribution)));
               }
               else {
                   System.out.println("big box " + i + " : " + distribution);
                   items-=distribution;
               }
           }
           for (int i = 1; i <= smallBox; i++) {
               System.out.println("small box " + i + " : " + distribution);
           }
       }

    }

    //items - array of ints
}
