package bai2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOSV {

    public static final String DB_URL = "jdbc:mysql://localhost:3306/qlsv?useUnicode=true&characterEncoding=UTF-8";
    public static final String DB_USER = "root";
    public static final String DB_PASS = "Matkhau2021";

    private Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    public boolean kiemTraTonTai(String maSV) throws ClassNotFoundException, SQLException {
        String sql = "SELECT MASV FROM sv WHERE MASV = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maSV);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean themMoiSinhVien(SinhVien sv) throws ClassNotFoundException, SQLException {
        String sql = "INSERT INTO sv (MASV, HODEM, TENSV, TELSV, EMAILSV) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, sv.getMaSV());
            stmt.setString(2, sv.getHoDem());
            stmt.setString(3, sv.getTen());
            stmt.setString(4, sv.getSdt());
            stmt.setString(5, sv.getEmail());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean capNhatThongTinSV(SinhVien sv) throws ClassNotFoundException, SQLException {
        String sql = "UPDATE sv SET HODEM = ?, TENSV = ?, TELSV = ?, EMAILSV = ? WHERE MASV = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, sv.getHoDem());
            stmt.setString(2, sv.getTen());
            stmt.setString(3, sv.getSdt());
            stmt.setString(4, sv.getEmail());
            stmt.setString(5, sv.getMaSV());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<SinhVien> truyVanDanhSachSV() throws ClassNotFoundException, SQLException {
        List<SinhVien> danhSachSV = new ArrayList<>();
        String sql = "SELECT MASV, HODEM, TENSV, TELSV, EMAILSV FROM sv ORDER BY MASV";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                danhSachSV.add(new SinhVien(
                        rs.getString("MASV"),
                        rs.getString("HODEM"),
                        rs.getString("TENSV"),
                        rs.getString("TELSV"),
                        rs.getString("EMAILSV")
                ));
            }
        }
        return danhSachSV;
    }

    public List<SinhVien> traCuuSinhVien(String maSV, String hoDem, String ten, String sdt, String email)
            throws ClassNotFoundException, SQLException {
        List<SinhVien> danhSachSV = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT MASV, HODEM, TENSV, TELSV, EMAILSV FROM sv WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (maSV != null && !maSV.trim().isEmpty()) {
            sql.append(" AND MASV LIKE ?");
            params.add("%" + maSV.trim() + "%");
        }
        if (hoDem != null && !hoDem.trim().isEmpty()) {
            sql.append(" AND HODEM LIKE ?");
            params.add("%" + hoDem.trim() + "%");
        }
        if (ten != null && !ten.trim().isEmpty()) {
            sql.append(" AND TENSV LIKE ?");
            params.add("%" + ten.trim() + "%");
        }
        if (sdt != null && !sdt.trim().isEmpty()) {
            sql.append(" AND TELSV LIKE ?");
            params.add("%" + sdt.trim() + "%");
        }
        if (email != null && !email.trim().isEmpty()) {
            sql.append(" AND EMAILSV LIKE ?");
            params.add("%" + email.trim() + "%");
        }
        sql.append(" ORDER BY MASV");

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                stmt.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    danhSachSV.add(new SinhVien(
                            rs.getString("MASV"),
                            rs.getString("HODEM"),
                            rs.getString("TENSV"),
                            rs.getString("TELSV"),
                            rs.getString("EMAILSV")
                    ));
                }
            }
        }
        return danhSachSV;
    }
}
