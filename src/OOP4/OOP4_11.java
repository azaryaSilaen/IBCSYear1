package OOP4;/*
Author: Azarya Silaen
 */

public class OOP4_11 {
    /*
    Write a java method that receives an array of Strings as a parameter and a letter.  The method returns the count of the elements in the array that start with the letter.
Use the linear search algorithm to find all the words required

*/
public static int find( String[] arr, String letter) {
    int counter = 0;
    for (int i = 0; i < arr.length; i++) {
        if (arr[i].substring(0,1).equalsIgnoreCase(letter)) {
            counter++;
        }
    }
    return counter;
}


        /*
Sample output:
Given arr = {“Apple”, “Pear”, “Mango”, “Potatp”}
The call to find(arr, “P”) returns 2.
     */


}
