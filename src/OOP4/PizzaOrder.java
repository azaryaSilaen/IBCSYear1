package OOP4;/*
Author: Azarya Silaen
 */

public class PizzaOrder {
    /*
   A single PizzaOrder includes information such as pizza type, price per box, and number of boxes.

A PizzaOrderTracker keeps track of a group pizza orders.
It specifies how many orders to track, allows for adding pizza order one at a time,
and prints all orders made. Other methods include manipulating an array of pizza orders.
     */

    private String pizzaType;
    private double pricePerBox;
    private int numBoxes;

    public PizzaOrder(String pizzaType, double pricePerBox, int numBoxes) {
        this.pizzaType = pizzaType;
        this.pricePerBox = pricePerBox;
        this.numBoxes = numBoxes;
    }

    public String getPizzaType() {
        return pizzaType;
    }

    public void setPizzaType(String pizzaType) {
        this.pizzaType = pizzaType;
    }

    public double getPricePerBox() {
        return pricePerBox;
    }

    public void setPricePerBox(double pricePerBox) {
        this.pricePerBox = pricePerBox;
    }

    public int getNumBoxes() {
        return numBoxes;
    }

    public void setNumBoxes(int numBoxes) {
        this.numBoxes = numBoxes;
    }

    @Override
    public String toString() {
        return "PizzaOrder :" + '\n' +
                "pizzaType =" + "\t" + pizzaType + '\n' +
                "pricePerBox = " + "\t" + pricePerBox + '\n' +
                "numBoxes = " + "\t" + numBoxes;

    }
}
