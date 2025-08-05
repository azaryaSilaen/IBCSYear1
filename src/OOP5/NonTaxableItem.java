package OOP5;/*
Author: Azarya Silaen
 */

public class NonTaxableItem extends StoreItem {

    private String Classification;

    public NonTaxableItem(String name, double price, String classification) {
        super(name, price);
        this.Classification = classification;
    }

    @Override
    public void setTax(double tax) {
        this.tax = 0;
    }

    public String getClassification() {
        return Classification;
    }

    public void setClassification(String classification) {
        Classification = classification;
    }


}
