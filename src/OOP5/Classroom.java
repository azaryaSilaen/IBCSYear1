package OOP5;/*
Author: Azarya Silaen
 */

public class Classroom {

    Teacher teacher;
    Student[] students;
    int numOfStudents;
    int index = 0;

    public Classroom(Teacher teacher, int numOfStudents) {
        this.teacher = teacher;
        this.numOfStudents = numOfStudents;
        students = new Student[numOfStudents];
    }

    public Classroom(String name, int age, double salary, String department, int numOfCourses, int numOfStudents) {
        teacher = new Teacher(name, age, salary, department, numOfCourses);
        this.numOfStudents = numOfStudents;
    }

    public int getNumOfStudents() {
        return numOfStudents;
    }

    public void setNumOfStudents(int numOfStudents) {
        this.numOfStudents = numOfStudents;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public String getTeacherName() {
        return teacher.getName();
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public void addStudent (Student newStudent) {
        if (index < numOfStudents) {
            students[index] = newStudent;
            index++;
        }
    }

}
