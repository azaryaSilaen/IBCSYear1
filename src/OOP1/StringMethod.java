package OOP1;/*
Author: Azarya Silaen
 */

public class StringMethod {
    public static void main(String[] args) {
        String word1 = "bbb";
        String word2 = "aaa";
        System.out.println(word1.compareTo(word2));
        System.out.println(word2.compareTo(word1));

        String word = "programming";
        int length = word.length(); //length of word is 11
        System.out.println(word.substring(10));//will NOT cause an error
        System.out.println(word.substring(11));//will NOT cause an error
       
    }
}
