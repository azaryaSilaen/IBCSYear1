package OOP5;/*
Author: Azarya Silaen
 */

public class Doctor {

    private int id;
    private String name;
    private boolean present;

    public Doctor(int id, String name, boolean present) {
        this.id = id;
        this.name = name;
        this.present = present;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", present=" + present +
                '}';
    }
}
