package OOP5;/*
Author: Azarya Silaen
 */

public class LoudDog extends Dog {

    private double size;

    public LoudDog(String name, double size) {
        super(name, size); //run constructor on the super class
    }

    @Override
    public String speak() {
        return super.speak().toUpperCase() + "," + super.speak().toUpperCase() + "!!!!!";
    }

    //I learn somethhing today, super super important, inheritance has super class and
}

