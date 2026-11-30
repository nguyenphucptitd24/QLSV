package bai1;

import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class frmQLSV extends javax.swing.JFrame {

    private static final String PH_MA_SV = "Mã SV";
    private static final String PH_HO_DEM = "Họ đệm";
    private static final String PH_TEN_SV = "Tên SV";
    private static final String PH_TEL_SV = "Số điện thoại của SV";
    private static final String PH_EMAIL_SV = "Email của SV";

    private final DAOSV daoSV = new DAOSV();

    public frmQLSV() {
        initComponents();
        setTitle("Quản lý sinh viên");
        setResizable(false);
        setLocationRelativeTo(null);
        setupPlaceholders();
        getContentPane().requestFocusInWindow();
    }

    private void setupPlaceholders() {
        applyPlaceholder(txtMaSV, PH_MA_SV);
        applyPlaceholder(txtHodem, PH_HO_DEM);
        applyPlaceholder(txtTenSV, PH_TEN_SV);
        applyPlaceholder(txtTelSV, PH_TEL_SV);
        applyPlaceholder(txtEmailSV, PH_EMAIL_SV);
    }

    private void applyPlaceholder(JTextField field, String placeholder) {
        field.setText(placeholder);
        field.setForeground(Color.GRAY);
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder) && field.getForeground().equals(Color.GRAY)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().trim().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

    private String getFieldValue(JTextField field, String placeholder) {
        String text = field.getText().trim();
        if (text.equals(placeholder) && field.getForeground().equals(Color.GRAY)) {
            return "";
        }
        return text;
    }

    private void resetForm() {
        resetField(txtMaSV, PH_MA_SV);
        resetField(txtHodem, PH_HO_DEM);
        resetField(txtTenSV, PH_TEN_SV);
        resetField(txtTelSV, PH_TEL_SV);
        resetField(txtEmailSV, PH_EMAIL_SV);
        getContentPane().requestFocusInWindow();
    }

    private void resetField(JTextField field, String placeholder) {
        field.setText(placeholder);
        field.setForeground(Color.GRAY);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtMaSV = new javax.swing.JTextField();
        txtHodem = new javax.swing.JTextField();
        txtTenSV = new javax.swing.JTextField();
        txtTelSV = new javax.swing.JTextField();
        txtEmailSV = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("QUẢN LÝ SINH VIÊN");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel2.setText("Mã SV:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel3.setText("Họ đệm:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel4.setText("Tên SV:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel5.setText("Số điện thoại:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel6.setText("Email:");

        txtMaSV.setText("Mã SV");
        txtMaSV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaSVActionPerformed(evt);
            }
        });

        txtHodem.setText("Họ đệm");

        txtTenSV.setText("Tên SV");

        txtTelSV.setText("Số điện thoại của SV");

        txtEmailSV.setText("Email của SV");

        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnAdd.setText("Thêm SV");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTelSV)
                            .addComponent(txtEmailSV)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtHodem, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtTenSV, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGap(32, 32, 32))
            .addGroup(layout.createSequentialGroup()
                .addGap(178, 178, 178)
                .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtHodem, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtTenSV, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtTelSV, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtEmailSV, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMaSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaSVActionPerformed
        txtHodem.requestFocusInWindow();
    }//GEN-LAST:event_txtMaSVActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String maSV = getFieldValue(txtMaSV, PH_MA_SV);
        String hodem = getFieldValue(txtHodem, PH_HO_DEM);
        String tenSV = getFieldValue(txtTenSV, PH_TEN_SV);
        String telSV = getFieldValue(txtTelSV, PH_TEL_SV);
        String emailSV = getFieldValue(txtEmailSV, PH_EMAIL_SV);

        if (maSV.isEmpty()) {
            System.out.println("Chưa nhập Mã SV");
            JOptionPane.showMessageDialog(this, "Chưa nhập Mã SV!", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (hodem.isEmpty()) {
            System.out.println("Chưa nhập Họ đệm của SV");
            JOptionPane.showMessageDialog(this, "Chưa nhập Họ đệm của SV!", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (tenSV.isEmpty()) {
            System.out.println("Chưa nhập Tên SV");
            JOptionPane.showMessageDialog(this, "Chưa nhập Tên SV!", "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            SV svobj = new SV(maSV, hodem, tenSV, telSV, emailSV);
            int kq = daoSV.addSV(svobj);
            if (kq == DAOSV.RESULT_ADDED) {
                System.out.println("Đã thêm mới 1 SV vào CSDL (bảng sv): Mã SV=" + maSV + ". Hãy xem trong CSDL!");
                JOptionPane.showMessageDialog(
                        this,
                        "Đã thêm mới 1 SV vào CSDL (bảng sv): Mã SV = " + maSV,
                        "Thành công",
                        JOptionPane.INFORMATION_MESSAGE
                );
                resetForm();
            } else if (kq == DAOSV.RESULT_EXISTS) {
                System.out.println("Mã SV=" + maSV + " đã tồn tại trong CSDL!");
                JOptionPane.showMessageDialog(
                        this,
                        "Mã sinh viên \"" + maSV + "\" đã tồn tại trong CSDL!",
                        "Trùng mã SV",
                        JOptionPane.WARNING_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Không thể thêm sinh viên vào CSDL!",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Chưa thêm thư viện MySQL Connector/J (.jar) vào Libraries của project!",
                    "Thiếu JDBC Driver",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Lỗi kết nối CSDL: " + e.getMessage(),
                    "Lỗi CSDL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnAddActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new frmQLSV().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextField txtEmailSV;
    private javax.swing.JTextField txtHodem;
    private javax.swing.JTextField txtMaSV;
    private javax.swing.JTextField txtTelSV;
    private javax.swing.JTextField txtTenSV;
    // End of variables declaration//GEN-END:variables
}
