package OOP5;/*
Author: Azarya Silaen
 */

public class StudentCourse extends Course{

    int grade;
    int classRank;
    String letterGrade;
    boolean hasPassed;

    public StudentCourse(String courseName, int grade, int classRank, String letterGrade) {
        super(courseName);
        this.grade = grade;
        this.classRank = classRank;
        this.letterGrade = letterGrade;

        setHasPassed();
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public int getClassRank() {
        return classRank;
    }

    public void setClassRank(int classRank) {
        this.classRank = classRank;
    }

    public String getLetterGrade() {
        return letterGrade;
    }

    public void setLetterGrade(String letterGrade) {
        this.letterGrade = letterGrade;
    }

    public boolean isHasPassed() {
        return hasPassed;
    }

    public void setHasPassed() {
        hasPassed = grade > 50 & !letterGrade.equals("F");
    }
}
