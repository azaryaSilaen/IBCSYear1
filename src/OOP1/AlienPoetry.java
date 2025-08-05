package OOP1;/*
Author: Azarya Silaen
 */

import java.util.Scanner;

public class AlienPoetry {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        //Enter a 3-word poem line: The quick dog
        //Poem in Alien line: Dog i The

        System.out.print("Enter a 3-word poem line: ");
        String poem = kb.nextLine();
        String first = poem.substring(0,1).toUpperCase() + poem.substring(1,poem.indexOf(" "));
        String last = poem.substring(poem.lastIndexOf(" ")+1,poem.lastIndexOf(" ")+2).toUpperCase() + poem.substring(poem.lastIndexOf(" ")+2);
        String middle = poem.substring(poem.indexOf(" ")+1,poem.lastIndexOf(" "));
        String middleCut = middle.substring(middle.length()/2,(middle.length()/2+1));
        System.out.println("Poem in Alien Line: " + last + " " + middleCut + " " + first);
    }
}
