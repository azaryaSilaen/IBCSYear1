package OOP5;/*
Author: Azarya Silaen
 */

public class InPatientTreatment extends Treatment{

    public InPatientTreatment(String date, Patient patient, Doctor doctor, String doctorActions, String doctorMeds, int room) {
        super(date, patient, doctor);
        this.doctorActions = doctorActions;
        this.doctorMeds = doctorMeds;
        this.room = room;
    }

    private String doctorActions;
    private String doctorMeds;
    private int room;

    public String getDoctorActions() {
        return doctorActions;
    }

    public void setDoctorActions(String doctorActions) {
        this.doctorActions = doctorActions;
    }

    public String getDoctorMeds() {
        return doctorMeds;
    }

    public void setDoctorMeds(String doctorMeds) {
        this.doctorMeds = doctorMeds;
    }

    public int getRoom() {
        return room;
    }

    public void setRoom(int room) {
        this.room = room;
    }


}
