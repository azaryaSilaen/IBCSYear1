package OOP7A;/*
Author: Azarya Silaen
 */

public class ClassList {
    private String[] names;
    private double[] gpas;
    private int counter = 0;

    public ClassList(int noOfStudents) {
        names = new String[noOfStudents];
        gpas = new double[noOfStudents];
    }

    public void addStudent(String name, double gpa) {
        names[counter] = name;
        gpas[counter] = gpa;
        counter++;
    }

    public void replaceStudent(int index, String name, double gpa) {
        names[index] = name;
        gpas[index] = gpa;
    }

    public double classAverage() {
        double sum = 0;

        for (int i = 0; i < gpas.length; i++) {
           sum += gpas[i];
        }
        return sum/gpas.length;
    }

    public String highestGPA() {
        double highest = gpas[0];
        int index = 0;
        for (int i = 0; i < gpas.length; i++) {
            if (gpas[i] > highest) {
                highest = gpas[i];
                index = i;
            }
        }
        return names[index];
    }
}


