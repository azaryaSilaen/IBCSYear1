package OOP2;/*
Author: Azarya Silaen
 */

public class Route {

    private double distance;
    private double inclination;
    private int timeTaken;

    public Route(double distance, double inclination, int timeTaken) {
        this.distance = distance;
        this.inclination = inclination;
        this.timeTaken = timeTaken;
    }

    public Route(double distance, int timeTaken) {
        this.distance = distance;
        inclination = 0;
        this.timeTaken = timeTaken;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getInclination() {
        return inclination;
    }

    public void setInclination(double inclination) {
        this.inclination = inclination;
    }

    public int getTimeTaken() {
        return timeTaken;
    }

    public void setTimeTaken(int timeTaken) {
        this.timeTaken = timeTaken;
    }

    public String toString() {
        return distance + "\n" +  inclination + "\n" + timeTaken;
    }
}
