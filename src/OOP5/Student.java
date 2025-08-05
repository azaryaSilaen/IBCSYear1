package OOP5;/*
Author: Azarya Silaen
 */

public class Student extends Person {

    private double gpa;
    private String degree;
    StudentCourse[] courses;

    public Student(String name, int age, double gpa, String degree, int numOfCourses) {
        super(name, age);
        this.gpa = gpa;
        this.degree = degree;
        courses = new StudentCourse[numOfCourses];
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    @Override
    public String getName() {
        return "student: " + super.getName();
    }
}
