package bai1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Lop truy xuat CSDL MySQL cho bang sv trong schema qlsv.
 * Luu y: Doi DB_USER va DB_PASS theo tai khoan MySQL tren may cua ban.
 */
public class DAOSV {

    public static final String DB_URL = "jdbc:mysql://localhost:3306/qlsv?useUnicode=true&characterEncoding=UTF-8";
    public static final String DB_USER = "root";
    public static final String DB_PASS = "phuc12a2k44@@";

    public static final int RESULT_ERROR = 0;
    public static final int RESULT_EXISTS = 3;
    public static final int RESULT_ADDED = 10;
    public static final int RESULT_UPDATED = 20;

    private Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    /**
     * Bai 1: Them moi 1 sinh vien vao bang sv.
     * Tra ve 10 neu them thanh cong, 3 neu trung MaSV, 0 neu loi.
     */
    public int addSV(SV vSV) throws ClassNotFoundException, SQLException {
        int result = RESULT_ERROR;
        String checkSql = "SELECT MASV FROM sv WHERE MASV = ?";
        String insertSql = "INSERT INTO sv (MASV, TENSV, HODEM, TELSV, EMAILSV) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setString(1, vSV.getMaSV());
            try (ResultSet rs = checkStmt.executeQuery()) {
                if (!rs.next()) {
                    try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                        insertStmt.setString(1, vSV.getMaSV());
                        insertStmt.setString(2, vSV.getTenSV());
                        insertStmt.setString(3, vSV.getHodem());
                        insertStmt.setString(4, vSV.getTelSV());
                        insertStmt.setString(5, vSV.getEmailSV());
                        if (insertStmt.executeUpdate() > 0) {
                            result = RESULT_ADDED;
                        }
                    }
                } else {
                    result = RESULT_EXISTS;
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi connect DB");
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    /**
     * Bai 2: Luu thong tin sinh vien (them moi neu chua co MaSV, cap nhat neu da ton tai).
     * Tra ve 10 neu them moi, 20 neu cap nhat, 0 neu loi.
     */
    public int saveOrUpdateSV(SV vSV) throws ClassNotFoundException, SQLException {
        String checkSql = "SELECT MASV FROM sv WHERE MASV = ?";
        String insertSql = "INSERT INTO sv (MASV, TENSV, HODEM, TELSV, EMAILSV) VALUES (?, ?, ?, ?, ?)";
        String updateSql = "UPDATE sv SET HODEM = ?, TENSV = ?, TELSV = ?, EMAILSV = ? WHERE MASV = ?";

        try (Connection conn = getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setString(1, vSV.getMaSV());
            try (ResultSet rs = checkStmt.executeQuery()) {
                if (!rs.next()) {
                    try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                        insertStmt.setString(1, vSV.getMaSV());
                        insertStmt.setString(2, vSV.getTenSV());
                        insertStmt.setString(3, vSV.getHodem());
                        insertStmt.setString(4, vSV.getTelSV());
                        insertStmt.setString(5, vSV.getEmailSV());
                        return insertStmt.executeUpdate() > 0 ? RESULT_ADDED : RESULT_ERROR;
                    }
                } else {
                    try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                        updateStmt.setString(1, vSV.getHodem());
                        updateStmt.setString(2, vSV.getTenSV());
                        updateStmt.setString(3, vSV.getTelSV());
                        updateStmt.setString(4, vSV.getEmailSV());
                        updateStmt.setString(5, vSV.getMaSV());
                        return updateStmt.executeUpdate() > 0 ? RESULT_UPDATED : RESULT_ERROR;
                    }
                }
            }
        }
    }

    /**
     * Bai 2: Lay danh sach tat ca sinh vien trong bang sv.
     */
    public List<SV> getAllSV() throws ClassNotFoundException, SQLException {
        List<SV> list = new ArrayList<>();
        String sql = "SELECT MASV, HODEM, TENSV, TELSV, EMAILSV FROM sv ORDER BY MASV";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new SV(
                        rs.getString("MASV"),
                        rs.getString("HODEM"),
                        rs.getString("TENSV"),
                        rs.getString("TELSV"),
                        rs.getString("EMAILSV")
                ));
            }
        }
        return list;
    }

    /**
     * Bai 2: Tra cuu sinh vien theo cac tieu chi nhap vao (bo trong se bo qua tieu chi do).
     */
    public List<SV> searchSV(String maSV, String hoDem, String tenSV, String telSV, String emailSV)
            throws ClassNotFoundException, SQLException {
        List<SV> list = new ArrayList<>();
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
        if (tenSV != null && !tenSV.trim().isEmpty()) {
            sql.append(" AND TENSV LIKE ?");
            params.add("%" + tenSV.trim() + "%");
        }
        if (telSV != null && !telSV.trim().isEmpty()) {
            sql.append(" AND TELSV LIKE ?");
            params.add("%" + telSV.trim() + "%");
        }
        if (emailSV != null && !emailSV.trim().isEmpty()) {
            sql.append(" AND EMAILSV LIKE ?");
            params.add("%" + emailSV.trim() + "%");
        }
        sql.append(" ORDER BY MASV");

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                stmt.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new SV(
                            rs.getString("MASV"),
                            rs.getString("HODEM"),
                            rs.getString("TENSV"),
                            rs.getString("TELSV"),
                            rs.getString("EMAILSV")
                    ));
                }
            }
        }
        return list;
    }
}
