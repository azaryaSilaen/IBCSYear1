package OOP5;/*
Author: Azarya Silaen
 */

public class TaxableItem extends StoreItem{

    public TaxableItem(String name, double price) {
        super(name, price);
        tax = 3.5;
    }

//    @Override
//    public double payablePrice(){
//        return super.payablePrice();
//    }



}
