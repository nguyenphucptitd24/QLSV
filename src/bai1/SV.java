package bai1;

/**
 * Lop thuc the thuan SV - dai dien, quan ly thong tin doi tuong sinh vien.
 */
public class SV {
    private String masv;
    private String hodem;
    private String tensv;
    private String telsv;
    private String emailsv;

    public SV() {
    }

    public SV(String vMaSV, String vHodem, String vTenSV, String vTelSV, String vEmailSV) {
        this.masv = vMaSV;
        this.hodem = vHodem;
        this.tensv = vTenSV;
        this.telsv = vTelSV;
        this.emailsv = vEmailSV;
    }

    public String getMaSV() {
        return masv;
    }

    public String getHodem() {
        return hodem;
    }

    public String getTenSV() {
        return tensv;
    }

    public String getTelSV() {
        return telsv;
    }

    public String getEmailSV() {
        return emailsv;
    }

    public void setMaSV(String vMaSV) {
        this.masv = vMaSV;
    }

    public void setHodem(String vHodem) {
        this.hodem = vHodem;
    }

    public void setTenSV(String vTenSV) {
        this.tensv = vTenSV;
    }

    public void setTelSV(String vTelSV) {
        this.telsv = vTelSV;
    }

    public void setEmailSV(String vEmailSV) {
        this.emailsv = vEmailSV;
    }
}
