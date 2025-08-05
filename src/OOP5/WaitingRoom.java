package OOP5;/*
Author: Azarya Silaen
 */

public class WaitingRoom {

    private Patient[] patients = new Patient[10];
    private int counter = 0;
    private int index = 0;

   public boolean add(Patient np) {
       if (counter < 10) {
           patients[counter] = np;
           counter++;
           return true;
       }
       else {
           return false;
       }
   }

   public void callNext() {
       System.out.println("Calling " + patients[index]);
       index++;
   }

   public int findNextIndex() {
       return index+1;
   }
   public boolean remove (int index) {
       if (index < 0 | index > 9) {
           return false;
       }
       else {
           patients[index] = null;
           return true;
       }
   }
}
