package OOP4;/*
Author: Azarya Silaen
 */

import java.util.ArrayList;

public class OOP4_14 {

    /*
    Write a method that receives an ArrayList of names and an array as parameters.
    The method copies a unique copy of all the values on the ArrayList into the array.
    That is, it copies the values only once (skips the duplicates)
Assume the array has just enough or more spaces for the unique values.
public void copyUnique(ArrayList names, String[] list){
}
If names = {“Sara”, “John”, “Sara”}
List should be = {“Sara”, “John”}
     */

    public void copyUnique(ArrayList<String> names, String[] list){

        list = new String[names.size()];
        int index = 0;
        for (int i = 0; i < names.size(); i++) {
            boolean duplicate = false;
            for (int j = 0; j < list.length; j++) {
                if (names.get(i).equals(list[j])) {
                    duplicate = true;
                }
            }
            if (!duplicate) {
                list[index] = names.get(i);
                index++;
            }
        }
    }
}
