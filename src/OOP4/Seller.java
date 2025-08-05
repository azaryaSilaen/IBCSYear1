package OOP4;/*
Author: Azarya Silaen
 */

public class Seller {

    /*
    An online store (Tokopedia) has many Seller.  Each Tokopedia seller has a list of Products they sell.
Write the following java class to create a text based Tokopedia program:
Product:  A product has an id, a price, a category (clothing, electronics, etc)
Create a class Product with all necessary getters and setters.
Seller:  A seller has a name, and a list (array) of maximum 100 Product.
Tokopedia: Tokopedia has a list (array) of Seller.
Design two useful methods for the class Seller, and two useful methods for the class Tokopedia.
     */

    private String name;
    private int index = 0;
    private Product[] products = new Product[100];

    public String getName() {
        return name;
    }

    public int totalProducts() {
        return index;
    }

    public void addProduct (Product newProduct) {
        if (index > 99) {
            System.out.println("max limit of products");
        }
        else {
            products[index] = newProduct;
            index++;
        }
    }

    public void addProduct (String id, double price, String category) {
        if (index > 99) {
            System.out.println("max limit of products");
        }
        else {
            Product newProduct = new Product(id,price,category);
            products[index] = newProduct;
            index++;
        }
    }

    public void replaceProduct (Product newProduct, String id) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].getId().equals(id)) {
                products[i] = newProduct;
                break;
            }
        }
    }

    public void replaceProduct (String newId, double newPrice, String newCategory, String oldId) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].getId().equals(oldId)) {
                Product newProduct = new Product(newId, newPrice, newCategory);
                products[i] = newProduct;
                break;
            }
        }
    }
}
