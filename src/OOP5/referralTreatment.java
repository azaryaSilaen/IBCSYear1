package OOP5;/*
Author: Azarya Silaen
 */

public class referralTreatment extends Treatment {

    private String referralClinic;
    private boolean ambulanceNeeded;

    public referralTreatment(String date, Patient patient, Doctor doctor, String referralClinic, boolean ambulanceNeeded) {
        super(date, patient, doctor);
        this.referralClinic = referralClinic;
        this.ambulanceNeeded = ambulanceNeeded;
    }

    public String getReferralClinic() {
        return referralClinic;
    }

    public void setReferralClinic(String referralClinic) {
        this.referralClinic = referralClinic;
    }

    public boolean isAmbulanceNeeded() {
        return ambulanceNeeded;
    }

    public void setAmbulanceNeeded(boolean ambulanceNeeded) {
        this.ambulanceNeeded = ambulanceNeeded;
    }
}
