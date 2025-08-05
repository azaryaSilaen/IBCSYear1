package OOP4;/*
Author: Azarya Silaen
 */

public class Product {

    /*
    An online store (Tokopedia) has many Seller.  Each Tokopedia seller has a list of Products they sell.
Write the following java class to create a text based Tokopedia program:
Product:  A product has an id, a price, a category (clothing, electronics, etc)
Create a class Product with all necessary getters and setters.
Seller:  A seller has a name, and a list (array) of maximum 100 Product.
Tokopedia: Tokopedia has a list (array) of Seller.
Design two useful methods for the class Seller, and two useful methods for the class Tokopedia.
     */

    private String id;
    private double price;
    private String category;

    public Product(String id, double price, String category) {
        this.id = id;
        this.price = price;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
