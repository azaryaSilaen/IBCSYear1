package OOP5;/*
Author: Azarya Silaen
 */

public class StoreItem {

    private String name;
    protected double tax = 0;
    private double price = 0;

    public StoreItem(String name, double price) {
        this.name = name;
        this.tax = 0;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double payablePrice() {
        return price+(price*tax);
    }

}
