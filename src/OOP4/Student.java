package OOP4;/*
Author: Azarya Silaen
 */

import java.util.Arrays;

public class Student {

    //attributes
    private String name;
    private String lastName;
    private double grades[] = new double[7];

    public Student(String name, String lastName) {
        this.name = name;
        this.lastName = lastName;
    }

    public double getAverage() {
        double sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum+=grades[i];
        }
        return sum/grades.length;
    }

    public String getLGrade (double grade) {
        if (grade >= 85) {
            return "A*";
        }
        else if (grade >= 70) {
            return "A";
        }
        else if (grade >= 60) {
            return "B";
        }
        else if (grade >= 50) {
            return "C";
        }
        else {
            return "C";
        }
    }
    //setter
    public void setName(String name) {
        this.name = name;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGrades(double[] grades) {
        this.grades = grades;
    }

    //getter
    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public double[] getGrades() {
        return grades;
    }

    @Override
    public String toString() {
        return name + "\b" + grades[0] + "\b" + grades[1] + "\b"
                + grades[2] + "\b" + grades[3] + "\b" + grades[4] + "\b"
                + grades[5] + "\b" + getAverage() + "\b" + getLGrade(getAverage());
    }
}
