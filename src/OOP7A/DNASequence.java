package OOP7A;/*
Author: Azarya Silaen
 */

public class DNASequence {
    public static void main(String[] args) {
        String sequence = "ATCGATCAGATCGATCAG";
        int count = countSubstring(sequence, "ATC");
        whatsItDo("WATCH");
    }

    public static int countSubstring(String dna, String pattern) {
        if (dna.length() == 2) {
           return 0;
        }
        else {
            if (dna.substring(0, 2).equals(pattern)) {
                return 1 + countSubstring(dna.substring(1,dna.length()-1), pattern);
            }
            else {
                return countSubstring(dna.substring(1,dna.length()-1), pattern);
            }
        }

    }

    public static void whatsItDo(String str) {
        int len = str.length();
        if (len > 1) {
            String temp = str.substring(0, len-1);
            whatsItDo(temp);
            System.out.println(temp);
        }
    }

}
