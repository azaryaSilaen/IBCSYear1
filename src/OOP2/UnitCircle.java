package OOP2;/*
Author: Azarya Silaen
 */

public class UnitCircle {
    public static void main(String[] args) {

        System.out.println("Radians: (cos, sin)");
        for (int i = 0; i <= 8; i++) {

            System.out.println(Math.round(i*Math.PI/4 * 100) / 100.0 + ":" + "(" +  Math.round(Math.cos(i*Math.PI/4) * 100) / 100.0 + ", " + Math.round(Math.sin(i*Math.PI/4) * 100) / 100.0 + ")");
        }
    }
}
