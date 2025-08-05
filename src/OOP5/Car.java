package OOP5;/*
Author: Azarya Silaen
 */

public class Car extends TaxableItem{

    private double discount;

    public Car(String name, double price) {

        super(name, price);

        if (price >= 100000) {
            tax = 0.35;
        }
        else  if (price >= 30000) {
             tax = 0.25;
        }
        else if (price >= 15000) {
             tax = 0.20;
        }

        if (payablePrice() >= 100000) {
            discount = 0.12;
        }
        else  if (payablePrice() >= 50000) {
            discount = 0.10;
        }
        else if (payablePrice() >= 20000) {
            discount = 0.05;
        }
    }

    @Override
    public double payablePrice(){
        return super.payablePrice()*(1-discount);
    }
}
