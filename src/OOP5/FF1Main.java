package OOP5;/*
Author: Azarya Silaen
 */

import java.util.ArrayList;

public class FF1Main {

    public static void main(String[] args) {
        addClient(new GClient(5333, "Azarya", new Dates(30,4,2023),new Dates(30,5,2023),new Room(), "mama"));
        clientList();
    }

    Room[] allRooms;
    static ArrayList<Client> allClients = new ArrayList<>();


    public int[] findRooms () {
        int[] temp = new int[allRooms.length];
        int counter = 0;
        for (int i = 0; i < allRooms.length; i++) {
            if (allRooms[i].getBedroom() == 2 & !allRooms[i].isEmpty()) {
                temp[counter] = i;
                counter++;
            }
        }
        int[] roomNum = new int[counter];
        for (int i = 0; i < roomNum.length ; i++) {
            roomNum[i] = temp[i];
        }
        return roomNum;
    }

    public static void addClient(Client newClient) {
        allClients.add(newClient);
    }

    public static void clientList() {
        for (int i = 0; i < allClients.size(); i++) {
            System.out.println(allClients.get(i).getName() + "\n" + "room number: " + allClients.get(i).getBedroom().getRoomNumber());
        }
    }
}
