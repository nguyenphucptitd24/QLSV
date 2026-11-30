package qlsv;

import javax.swing.UIManager;

/**
 * Diem khoi chay chinh cua ung dung Quan Ly Sinh Vien.
 */
public class QLSV {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // Su dung Look & Feel mac dinh neu khong ap dung duoc System Look & Feel
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new frmQLSV().setVisible(true);
            }
        });
    }
}
