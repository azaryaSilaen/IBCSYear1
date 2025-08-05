package OOP5;/*
Author: Azarya Silaen
 */

public class Client
{ private int customerID;
    private String name;
    private Dates arrive;
    private Dates leave;
    private Room bedroom;
    public Client(int id, String c, Dates dateIn, Dates dateOut, Room r) { setCustomerID(id);
        setName(c);
        setArrive(dateIn);
        setLeave(dateOut);
        setBedroom(r);
    }
    public void setCustomerID(int id) {customerID = id;}
    public void setName(String c) {name = c;}
    public void setArrive(Dates dateIn) {arrive = dateIn;}
    public void setLeave(Dates dateOut) {leave = dateOut;}
    public void setBedroom(Room r) {bedroom = r;}
    public int getCustomerID() {return customerID;}
    public String getName() {return name;}
    public Dates getArrive() {return arrive;}
    public Dates getLeave() {return leave;}
    public Room getBedroom() {return bedroom;}

    public void bill()
    {
        System.out.println("Name: " + "\t" + name);
        System.out.println("room number: " + "\t" + bedroom.getRoomNumber());
        System.out.println("date of arrival: " + "\t" + arrive);
        System.out.println("date of leave: " + "\t" + leave);
        System.out.println("number of nights: " + "\t" + Dates.StayDays(arrive, leave));
        System.out.println("total cost: " + "\t" + (bedroom.getPrice()*Dates.StayDays(arrive, leave)));
        // method that calculates the bill for this client
    }
}



