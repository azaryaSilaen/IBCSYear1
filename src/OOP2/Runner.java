package OOP2;/*
Author: Azarya Silaen
 */

public class Runner {

    private double height;
    private double weight;
    private String name;
    private int days;
    private int totalSteps;

    public Runner(double height, double weight, String name, int days, int totalSteps) {
        this.height = height;
        this.weight = weight;
        this.name = name;
        this.days = days;
        this.totalSteps = totalSteps;
    }

    public Runner( String name, int days, int totalSteps) {
        this.name = name;
        this.days = days;
        this.totalSteps = totalSteps;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public int getTotalSteps() {
        return totalSteps;
    }

    public void setTotalSteps(int totalSteps) {
        this.totalSteps = totalSteps;
    }

    @Override
    public String toString() {
       return name + "\n" +  weight + "\n" + height + "\n" + totalSteps + "\n" + days;
    }
}
