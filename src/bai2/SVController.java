package bai2;

import java.sql.SQLException;
import java.util.List;

public class SVController {

    private final DAOSV daoSV;
    private final frmTraCuuSV view;

    public SVController(frmTraCuuSV view) {
        this.view = view;
        this.daoSV = new DAOSV();
    }

    public void loadDanhSachSV() {
        try {
            List<SinhVien> danhSachSV = daoSV.truyVanDanhSachSV();
            view.hienThiGiaoDienVaDanhSach(danhSachSV);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Chua the tai danh sach SV tu CSDL: " + e.getMessage());
        }
    }

    public void luuThongTinSV(String maSV, String hoDem, String ten, String sdt, String email) {
        String vMaSV = maSV == null ? "" : maSV.trim();
        String vHoDem = hoDem == null ? "" : hoDem.trim();
        String vTen = ten == null ? "" : ten.trim();
        String vSdt = sdt == null ? "" : sdt.trim();
        String vEmail = email == null ? "" : email.trim();

        if (vMaSV.isEmpty() || vHoDem.isEmpty() || vTen.isEmpty()) {
            view.baoLoi("Thiếu thông tin Mã, Họ đệm hoặc Tên sinh viên!");
            return;
        }

        SinhVien sv = new SinhVien(vMaSV, vHoDem, vTen, vSdt, vEmail);

        try {
            boolean ketQuaTonTai = daoSV.kiemTraTonTai(sv.getMaSV());
            if (ketQuaTonTai) {
                boolean capNhatThanhCong = daoSV.capNhatThongTinSV(sv);
                if (!capNhatThanhCong) {
                    view.baoLoi("Không thể cập nhật thông tin sinh viên!");
                    return;
                }
            } else {
                boolean themMoiThanhCong = daoSV.themMoiSinhVien(sv);
                if (!themMoiThanhCong) {
                    view.baoLoi("Không thể thêm mới sinh viên!");
                    return;
                }
            }

            List<SinhVien> danhSachSVCapNhat = daoSV.truyVanDanhSachSV();
            view.capNhatGiaoDien(danhSachSVCapNhat);

            if (ketQuaTonTai) {
                view.thongBao("Đã cập nhật thông tin sinh viên có mã " + vMaSV + " thành công!");
            } else {
                view.thongBao("Đã thêm mới sinh viên có mã " + vMaSV + " thành công!");
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            view.baoLoi("Chưa thêm thư viện MySQL Connector/J (.jar) vào Libraries của project!");
        } catch (SQLException e) {
            e.printStackTrace();
            view.baoLoi("Lỗi kết nối hoặc truy vấn CSDL: " + e.getMessage());
        }
    }

    public void traCuuSV(String maSV, String hoDem, String ten, String sdt, String email) {
        try {
            List<SinhVien> danhSachSV = daoSV.traCuuSinhVien(maSV, hoDem, ten, sdt, email);
            view.capNhatGiaoDien(danhSachSV);
            if (danhSachSV.isEmpty()) {
                view.thongBao("Không tìm thấy sinh viên phù hợp!");
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            view.baoLoi("Chưa thêm thư viện MySQL Connector/J (.jar) vào Libraries của project!");
        } catch (SQLException e) {
            e.printStackTrace();
            view.baoLoi("Lỗi kết nối hoặc truy vấn CSDL: " + e.getMessage());
        }
    }
}
