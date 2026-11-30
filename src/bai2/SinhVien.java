package bai2;

public class SinhVien {
    private String maSV;
    private String hoDem;
    private String ten;
    private String sdt;
    private String email;

    public SinhVien() {
    }

    public SinhVien(String maSV, String hoDem, String ten, String sdt, String email) {
        this.maSV = maSV;
        this.hoDem = hoDem;
        this.ten = ten;
        this.sdt = sdt;
        this.email = email;
    }

    public String getMaSV() {
        return maSV;
    }

    public String getHoDem() {
        return hoDem;
    }

    public String getTen() {
        return ten;
    }

    public String getSdt() {
        return sdt;
    }

    public String getEmail() {
        return email;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public void setHoDem(String hoDem) {
        this.hoDem = hoDem;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
