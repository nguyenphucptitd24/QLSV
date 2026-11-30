package bai2;

import javax.swing.UIManager;

public class AddSV2 {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new frmTraCuuSV().setVisible(true);
            }
        });
    }
}
