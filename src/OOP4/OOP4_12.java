package OOP4;/*
Author: Azarya Silaen
 */

public class OOP4_12 {
    /*
    Given an array of numbers, and a value that needs to be found,
    write an implementation of a method that conducts binary search returning
    the index of the location where the valueSearched is found or -1 if not found
     */

    public static void main(String[] args) {
        int[] test = {1,3,6,9,11,23,44,53,100};
        System.out.println(binarySearch(test, 53));
    }
    public static int binarySearch(int arrayNum[], int valueSearched) {
        int min = 0;
        int max = arrayNum.length-1;
        while (max >= min) {
            int medium = (max+min)/2;
            if (arrayNum[medium] == valueSearched) {
                return medium;
            }
            else if (valueSearched > arrayNum[medium]) {
                min = medium+1;
            }
            else {
                max = medium-1;
            }
        }
        return -1;
    }
}
