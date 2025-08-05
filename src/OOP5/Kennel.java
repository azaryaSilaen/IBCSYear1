package OOP5;/*
Author: Azarya Silaen
 */

import java.util.ArrayList;

public class Kennel {

    ArrayList<Pet> pets = new ArrayList<>();

    public void add (Pet newPet) {
        pets.add(newPet);
    }

    public void allSpeak () {
        for (int i = 0; i < pets.size(); i++) {
            System.out.println(pets.get(i).getName() + ": " + pets.get(i).speak());
        }
    }

}

class KennelTester {
    public static void main(String[] args) {
        Kennel k1 = new Kennel();

        k1.add(new Dog("mamamia",100 ));
        k1.add(new Cat("slay", 50, true));
        k1.add(new LoudDog("TooLoud", 125));
        k1.allSpeak();
    }
}