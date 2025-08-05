package OOP5;/*
Author: Azarya Silaen
 */

public class Teacher extends Person {

    private double salary;
    private String department;
    Course[] courses;

    public Teacher(String name, int age, double salary, String department, int numOfCourses) {
        super(name, age);
        this.salary = salary;
        this.department = department;
        courses = new Course[numOfCourses];
    }


    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getName() {
        return "professor: " + super.getName();
    }
}
