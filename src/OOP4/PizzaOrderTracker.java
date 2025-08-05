package OOP4;/*
Author: Azarya Silaen
 */

public class PizzaOrderTracker {

    /*
   A single PizzaOrder includes information such as pizza type, price per box, and number of boxes.

A PizzaOrderTracker keeps track of a group pizza orders.
It specifies how many orders to track, allows for adding pizza order one at a time,
and prints all orders made. Other methods include manipulating an array of pizza orders.
     */
     PizzaOrder[] pizzas;
     private int counter = 0;

    public PizzaOrderTracker(PizzaOrder[] pizzas) {
        this.pizzas = pizzas;
    }

    public int numOrderTracker () {
        return pizzas.length;
    }

    public void addPizza (PizzaOrder newPizza) {
        pizzas[counter] = newPizza;
        counter++;
    }

    public void printOrder () {
        for (int i = 0; i < pizzas.length; i++) {
            System.out.println("pizza " + i);
            System.out.println(pizzas[i]);
            System.out.println();
        }
    }

    public double costPerOrder(int index) {
            return pizzas[index].getPricePerBox()*pizzas[index].getNumBoxes();
    }

    public double averageCostPerOrder() {
        double sum = 0;
        for (int i = 0; i < pizzas.length; i++) {
            sum += costPerOrder(i);
        }

        return sum/pizzas.length;
    }

    public PizzaOrder[] sortPricePerOrder() {
        PizzaOrder[] sorted = pizzas;
        for (int i = 0; i < sorted.length - 1; i++) {
            int index = i;
            double smallest = costPerOrder(index);
            for (int j = i + 1; j < sorted.length; j++) {
                if (costPerOrder(index) < smallest) {
                    index = j;
                    smallest = costPerOrder(index);
                }
            }
            if (index != i) {
                PizzaOrder temp = sorted[index];
                sorted[index] = sorted[i];
                sorted[i] = temp;
            }
        }
        return sorted;
    }

}
