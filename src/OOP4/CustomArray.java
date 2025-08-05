package OOP4;/*
Author: Azarya Silaen
 */

import OOP3.Formula;

import java.util.Locale;

public class CustomArray {

    public int search(int[] arr, int numToSearch) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == numToSearch) {
                return i;
            }
        }
        return -1;
    }
    // - returns the index of numToSearch, -1 otherwise

    public int[] getSubArray(int[] arr, int start, int end)  {
        int[] result = new int[end-start+1];

        for (int i = 0; i < result.length; i++) {
            result[i] = arr[i+start];
        }
        return result;
    }
    //- creates and returns a sub array from index start to index end

    public int getRandomNum(int[] arr) {
        return arr[Formula.randomInt(0,arr.length-1)];
    }
    //- returns the random number from array arr

    public int[] makeEvensArray(int[] arr) {
        int index = 0;
        int[] temp = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]%2 == 0) {
                temp[index] = arr[i];
                index++;
            }
        }
        int[] result = new int[index];
        for (int i = 0; i < index; i++) {
            result[i] = temp[i];
        }
        return result;
    }
    //- creates and returns a array of even numbers from array arr

    public int[] getNumOfVowels(String[] words) {
        int counter = 0;
        int[] result = new int[words.length];
        for (int i = 0; i < result.length; i++) {
           for (int j = 0; j < words[i].length(); j++) {
               if (words[i].toLowerCase().charAt(j) == 'a' | words[i].toLowerCase().charAt(j) == 'e' |
                       words[i].toLowerCase().charAt(j) == 'i' | words[i].toLowerCase().charAt(j) == 'o' |
                       words[i].toLowerCase().charAt(j) == 'u') {
                   counter++;
               }
           }
           result[i] = counter;
        }
        return result;
    }
    //- returns an array of integers that stores the number of vowels in each word in the words array

    /*
    public String[] reverseWords(String[] words) {

    }
    //- creates and returns and array of string that stores the reversed version of each word in the words array and with the whole array in reversed

    public boolean isThereDuplicates(int[] arr) {

    }
    //- return true if there are duplicates in array arr, false otherwise

    public String[] shiftOne(String[] words) {

    }
    //- shifts the elements of the words array one step to the right, returns the shifter array

    public String[] swapWords(String[] words) {

    }
    //- swaps the elements in odd index to elements in even index

     */
}
