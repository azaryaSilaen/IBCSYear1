package OOP5;/*
Author: Azarya Silaen
 */

public class AmbulatoryTreatment extends Treatment {

    private String doctorActions;
    private String doctorMeds;

    public AmbulatoryTreatment(String date, Patient patient, Doctor doctor, String doctorActions, String doctorMeds) {
        super(date, patient, doctor);
        this.doctorActions = doctorActions;
        this.doctorMeds = doctorMeds;
    }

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
}
