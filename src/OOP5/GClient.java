package OOP5;/*
Author: Azarya Silaen
 */

import java.util.ArrayList;

public class GClient extends Client {

    private String groupName;


    public GClient(int id, String c, Dates dateIn, Dates dateOut, Room r, String groupName) {
        super(id, c, dateIn, dateOut, r);
        this.groupName = groupName;
    }

    @Override
    public String getName() {
        return groupName + ": " + super.getName();

    }
}
