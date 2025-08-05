package OOP5;/*
Author: Azarya Silaen
 */

public class Cat extends Pet {

    private double size;
    private Boolean stray;

    public Cat(String name, double size, boolean stray) {
        super(name); //run constructor on the super class
        this.size = size;
        this.stray = stray;
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public Boolean getStray() {
        return stray;
    }

    public void setStray(Boolean stray) {
        this.stray = stray;
    }

    @Override
    public String speak() {
        return "Miaw";
    }
}

