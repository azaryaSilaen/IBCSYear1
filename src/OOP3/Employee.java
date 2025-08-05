package OOP3;/*
Author: Azarya Silaen
 */

public class Employee {
    private String name;
    private double totalSales;
    private double bonus;

    public Employee(String name, double totalSales) {
        this.name = name;
        this.totalSales = totalSales;
        bonus = 250;
    }

    public void determineBonus() {
        double sales = totalSales;
        if (totalSales > 5000000) {
            bonus+= 500;
        }

        /*
        do {
            if (sales > 5000000) {
                bonus+= 500;
                sales -= 5000000;
            }
        } while (sales > 5000000);

         */
    }
}
