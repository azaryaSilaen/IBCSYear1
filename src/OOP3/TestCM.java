package OOP3;/*
Author: Azarya Silaen
 */

class TestCM {

    public static void main(String[] args) {

        CodeMaker cv = new CodeMaker();

        System.out.println("-------------- is valid length");
        System.out.println(cv.isValidLength("Java"));           // false
        System.out.println(cv.isValidLength("Java!!!!"));       // true
        System.out.println(cv.isValidLength("Inheritance"));    // true

        System.out.println("-------------- is valid text");
        System.out.println(cv.isValidText("Java!!!!"));         // false
        System.out.println(cv.isValidText("Inhe!ritan!ce"));    // false
        System.out.println(cv.isValidText("!Inhe!ritan!ce"));   // true
        System.out.println(cv.isValidText("!!Inhe"));           // false

        System.out.println("-------------- makeCode");
        System.out.println(cv.makeCode("Java!!!!", 5, 123));         // null
        System.out.println(cv.makeCode("Inhe!ritan!ce", 5, 123));    // null
        System.out.println(cv.makeCode("!Inhe!ritan!ce", 5, 1234));  // null
        System.out.println(cv.makeCode("!Inhe!ritan!ce", 5, 123));   // !Inhe123!ritan!ce
        System.out.println(cv.makeCode("!!Programming!!", 15, 456)); // null
        System.out.println(cv.makeCode("!!Programming!!", 1, 456));  // !456!Programming!!

        /*
        System.out.println("-------------- getEnhancedCode");
        System.out.println(cv.getEnhancedCode("Java!!!!", 5, 123));         // null
        System.out.println(cv.getEnhancedCode("Inhe!ritan!ce", 5, 123));    // null
        System.out.println(cv.getEnhancedCode("!Para!meter!s", 5, 1234));  // null
        System.out.println(cv.getEnhancedCode("!Para!meter!s", 5, 123));   // !CSPara123!CSmeter!CSs
        System.out.println(cv.getEnhancedCode("!!Parameters!!", 15, 456)); // null
        System.out.println(cv.getEnhancedCode("!!Parameters!!", 1, 456));  // !CS456!CSParameters!CS!CS

         */

    }
}