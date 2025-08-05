package OOP5;/*
Author: Azarya Silaen
 */

public class Dog extends Pet {

    private double size;

    public Dog(String name, double size) {
        super(name); //run constructor on the super class
        this.size = size;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    @Override
    public String speak() {
        return "guk";
    }
}
