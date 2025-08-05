package OOP2;/*
Author: Azarya Silaen
 */

public class StudentIATester {
    public static void main(String[] args) {

        StudentIA st1 = new StudentIA("jaime", "34567", false);
        StudentIA st2 = new StudentIA("kelly", "34544", true);
        System.out.println(st1);
        System.out.println(st1.getSchoolCode());
        System.out.println(StudentIA.schoolCode);


    }
}
