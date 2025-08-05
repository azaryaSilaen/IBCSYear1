package OOP2;/*
Author: Azarya Silaen
 */

public class StudentIA {
    //attributes
    private String name;
    private String id;

    //school code is the same
    public static String schoolCode = "30108";
    //NOT an instance variable / CLASS variable (static);
    private boolean isCompleted;
    public static int countCompleted = 0;
    public static int countStudent = 0;

    public StudentIA(String name, String id, boolean isCompleted) {
        this.name = name;
        this.id = id;
        this.isCompleted = isCompleted;
        countStudent++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSchoolCode() {
        return schoolCode;
    }

    public static void setSchoolCode(String schoolCode) {
        StudentIA.schoolCode = schoolCode;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
        countCompleted++;
    }

    @Override
    public String toString() {
        return "name = " + name + '\n' +
                "id = " + id + '\n' +
                "schoolCode = " + schoolCode + '\n' +
                "isCompleted = " + isCompleted;
    }
}
