package qlsv.bai2;

import javax.swing.UIManager;

/**
 * Diem khoi chay cho Bai 2 (MVC - Luu & Tra cuu thong tin sinh vien).
 * Trong NetBeans: chuot phai file nay -> Run File (Shift + F6).
 */
public class AddSV2 {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // Dung Look & Feel mac dinh
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new frmTraCuuSV().setVisible(true);
            }
        });
    }
}
