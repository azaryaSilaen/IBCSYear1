package OOP4;/*
Author: Azarya Silaen
 */

import OOP7A.ClassList;

import java.util.ArrayList;

public class GradeBook {

    //attribute
    ArrayList<Student> classList = new ArrayList<>();

    public void addStudent(Student s) {
        classList.add(s);
    }

    public void removeStudent (String name) {
        if (!classList.removeIf(n -> (n.getName().equals(name)))) {
            System.out.println("Student not found");
        }
    }

    public void printAll() {
        for (Student i : classList) {
            System.out.println(i);
        }
    }

    public void getStudent(String name) {
        System.out.println("Name" + "\b" + "Business" + "\b" + "Math" + "\b" + "Computer Science"
                + "\b" + "English" + "\b" + "Indonesia" + "\b" + "Economics" );
        for (Student i : classList) {
            if (i.getName().equals(name)) {
                System.out.println(i);
            }
        }
    }
}
