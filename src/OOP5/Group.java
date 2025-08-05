package OOP5;/*
Author: Azarya Silaen
 */

public class Group {
    private String name; // name of group
    private int number; // number of rooms allocated to the group


    public Group(String name, int number) {
        this.name = name;
        this.number = number;
    }


    public String getName() {
        return name;
    }


    public int getNumber() {
        return number;
    }


    int[] gRooms = new int[number];
    // array to hold Room numbers allocated to the group


    public double dayCost(Room[] allRooms) {
        double total = 0;
      for (int i = 0; i < allRooms.length; i++) {
          total+=allRooms[i].getPrice();
      }
      return  total;
// method that calculates the cost for the group for one night
    }

}

