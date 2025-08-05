package OOP3;/*
Author: Azarya Silaen
 */

public class CodeMaker {
   public boolean isValidLength (String text) {
       if (text.length() >= 8) {
           return true;
       }
       else {
           return false;
       }
   }
   public boolean isValidText (String text) {
       int checker = 0;
       if (isValidLength(text)) {
           for (int i = 0; i <= text.length()/2; i++) {
               if (text.charAt(i) == '!') {
                   checker++;
               }
           }
           return checker >= 2;
       }
       else {
           return false;
       }
   }

    public String makeCode(String text, int index, int num) {
       if (isValidText(text) && num >= 100 & num <= 999 & index < text.length() & index >= 0) {
           return text.substring(0,index) + num + text.substring(index);
       }
       else {
           return null;
       }
    }

    public String getEnhancedCode(String text, int index, int num) {
       return "";
    }
}
