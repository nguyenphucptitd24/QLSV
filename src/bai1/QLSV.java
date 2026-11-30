package bai1;

import javax.swing.UIManager;

public class QLSV {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new frmQLSV().setVisible(true);
            }
        });
    }
}
