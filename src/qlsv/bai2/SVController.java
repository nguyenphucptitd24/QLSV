package qlsv.bai2;

import java.sql.SQLException;
import java.util.List;
import qlsv.DAOSV;
import qlsv.SV;

/**
 * Tang Controller (MVC) cho Use Case "Luu thong tin sinh vien" & "Tra cuu thong tin sinh vien".
 */
public class SVController {

    private final DAOSV daoSV;
    private final frmTraCuuSV view;

    public SVController(frmTraCuuSV view) {
        this.view = view;
        this.daoSV = new DAOSV();
    }

    /**
     * Xu ly su kien bam nut "Luu thong tin sinh vien".
     */
    public void luuThongTinSV(String maSV, String hoDem, String tenSV, String telSV, String emailSV) {
        String vMaSV = maSV == null ? "" : maSV.trim();
        String vHoDem = hoDem == null ? "" : hoDem.trim();
        String vTenSV = tenSV == null ? "" : tenSV.trim();
        String vTelSV = telSV == null ? "" : telSV.trim();
        String vEmailSV = emailSV == null ? "" : emailSV.trim();

        // Ngoai le 1: Thieu Ma SV, Ho dem hoac Ten SV
        if (vMaSV.isEmpty() || vHoDem.isEmpty() || vTenSV.isEmpty()) {
            view.showWarning("Thiếu thông tin Mã, Họ đệm hoặc Tên sinh viên!");
            return;
        }

        // Khoi tao thuc the thuan SV
        SV sv = new SV(vMaSV, vHoDem, vTenSV, vTelSV, vEmailSV);

        try {
            int result = daoSV.saveOrUpdateSV(sv);
            if (result == DAOSV.RESULT_ADDED) {
                view.showInfo("Đã thêm mới sinh viên có mã " + vMaSV + " thành công!");
                loadDanhSachSV();
            } else if (result == DAOSV.RESULT_UPDATED) {
                view.showInfo("Đã cập nhật thông tin sinh viên có mã " + vMaSV + " thành công!");
                loadDanhSachSV();
            } else {
                view.showError("Không thể lưu thông tin sinh viên!");
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            view.showError("Chưa thêm thư viện MySQL Connector/J (.jar) vào Libraries của project!");
        } catch (SQLException e) {
            e.printStackTrace();
            view.showError("Lỗi kết nối hoặc truy vấn CSDL: " + e.getMessage());
        }
    }

    /**
     * Xu ly su kien bam nut "Tra cuu thong tin sinh vien".
     */
    public void traCuuSV(String maSV, String hoDem, String tenSV, String telSV, String emailSV) {
        try {
            List<SV> list = daoSV.searchSV(maSV, hoDem, tenSV, telSV, emailSV);
            view.hienThiDanhSachSV(list);
            if (list.isEmpty()) {
                view.showInfo("Không tìm thấy sinh viên phù hợp!");
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            view.showError("Chưa thêm thư viện MySQL Connector/J (.jar) vào Libraries của project!");
        } catch (SQLException e) {
            e.printStackTrace();
            view.showError("Lỗi kết nối hoặc truy vấn CSDL: " + e.getMessage());
        }
    }

    /**
     * Tai toan bo danh sach sinh vien tu CSDL len bang.
     */
    public void loadDanhSachSV() {
        try {
            List<SV> list = daoSV.getAllSV();
            view.hienThiDanhSachSV(list);
        } catch (ClassNotFoundException | SQLException e) {
            // Neu chua ket noi DB luc moi mo form thi giu bang trong, khong chan khoi dong UI
            System.err.println("Chua the tai danh sach SV tu CSDL: " + e.getMessage());
        }
    }
}
