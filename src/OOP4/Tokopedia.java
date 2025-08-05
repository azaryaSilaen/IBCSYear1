package OOP4;/*
Author: Azarya Silaen
 */

import java.util.ArrayList;

public class Tokopedia {

    /*
    An online store (Tokopedia) has many Seller.  Each Tokopedia seller has a list of Products they sell.
Write the following java class to create a text based Tokopedia program:
Product:  A product has an id, a price, a category (clothing, electronics, etc)
Create a class Product with all necessary getters and setters.
Seller:  A seller has a name, and a list (array) of maximum 100 Product.
Tokopedia: Tokopedia has a list (array) of Seller.
Design two useful methods for the class Seller, and two useful methods for the class Tokopedia.
     */

   ArrayList<Seller> sellers = new ArrayList<>();

   public void removeDuplicate () {
      for (int i = 0; i < sellers.size(); i++) {
         for (int j = i+1; j < sellers.size(); j++) {
            if (sellers.get(i).getName().equals(sellers.get(j).getName())) {
               sellers.remove(j);
            }
         }
      }
   }

   public int totalSellers() {
      return sellers.size();
   }
   public int totalProducts () {
      int sum = 0;
      for (int i = 0; i < sellers.size(); i++) {
         sum+=sellers.get(i).totalProducts();
      }

      return sum;
   }

   public double averageProductsPerSeller() {

      return totalProducts()/(double)totalSellers();
   }
}
