package bai2;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmTraCuuSV extends javax.swing.JFrame {

    private final SVController controller;

    public frmTraCuuSV() {
        initComponents();
        setTitle("Chương trình quản lý điểm - Tra cứu thông tin sinh viên");
        setLocationRelativeTo(null);
        this.controller = new SVController(this);
        this.controller.loadDanhSachSV();
    }

    public void hienThiGiaoDienVaDanhSach(List<SinhVien> danhSachSV) {
        DefaultTableModel model = (DefaultTableModel) tblSV.getModel();
        model.setRowCount(0);
        int stt = 1;
        for (SinhVien sv : danhSachSV) {
            model.addRow(new Object[]{
                stt++,
                sv.getMaSV(),
                sv.getHoDem(),
                sv.getTen(),
                sv.getSdt(),
                sv.getEmail()
            });
        }
    }

    public void capNhatGiaoDien(List<SinhVien> danhSachSVCapNhat) {
        hienThiGiaoDienVaDanhSach(danhSachSVCapNhat);
    }

    public void thongBao(String message) {
        JOptionPane.showMessageDialog(this, message, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }

    public void baoLoi(String message) {
        JOptionPane.showMessageDialog(this, message, "Thông báo lỗi", JOptionPane.WARNING_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblHeader = new javax.swing.JLabel();
        pnlMenu = new javax.swing.JPanel();
        lblMenuQLD = new javax.swing.JLabel();
        lblMenuTraCuu = new javax.swing.JLabel();
        lblMenuBaiTap = new javax.swing.JLabel();
        lblMenuNhatKy = new javax.swing.JLabel();
        lblMenuDoiMK = new javax.swing.JLabel();
        lblMenuThoat = new javax.swing.JLabel();
        lblSectionTitle = new javax.swing.JLabel();
        lblMaSV = new javax.swing.JLabel();
        lblHodem = new javax.swing.JLabel();
        lblTenSV = new javax.swing.JLabel();
        lblTelSV = new javax.swing.JLabel();
        lblEmailSV = new javax.swing.JLabel();
        txtMaSV = new javax.swing.JTextField();
        txtHodem = new javax.swing.JTextField();
        txtTenSV = new javax.swing.JTextField();
        txtTelSV = new javax.swing.JTextField();
        txtEmailSV = new javax.swing.JTextField();
        btnTraCuu = new javax.swing.JButton();
        btnLuu = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSV = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 16));
        lblHeader.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHeader.setText("CHƯƠNG TRÌNH QUẢN LÝ ĐIỂM");

        pnlMenu.setBackground(new java.awt.Color(34, 34, 34));

        lblMenuQLD.setForeground(new java.awt.Color(255, 255, 255));
        lblMenuQLD.setText("Quản lý điểm");

        lblMenuTraCuu.setFont(new java.awt.Font("Segoe UI", 1, 12));
        lblMenuTraCuu.setForeground(new java.awt.Color(255, 255, 255));
        lblMenuTraCuu.setText("Tra cứu");

        lblMenuBaiTap.setForeground(new java.awt.Color(255, 255, 255));
        lblMenuBaiTap.setText("Bài tập");

        lblMenuNhatKy.setForeground(new java.awt.Color(255, 255, 255));
        lblMenuNhatKy.setText("Nhật ký giảng dạy");

        lblMenuDoiMK.setForeground(new java.awt.Color(255, 255, 255));
        lblMenuDoiMK.setText("Đổi mật khẩu");

        lblMenuThoat.setForeground(new java.awt.Color(255, 255, 255));
        lblMenuThoat.setText("Thoát");
        lblMenuThoat.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblMenuThoat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblMenuThoatMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblMenuQLD)
                .addGap(24, 24, 24)
                .addComponent(lblMenuTraCuu)
                .addGap(24, 24, 24)
                .addComponent(lblMenuBaiTap)
                .addGap(24, 24, 24)
                .addComponent(lblMenuNhatKy)
                .addGap(24, 24, 24)
                .addComponent(lblMenuDoiMK)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 150, Short.MAX_VALUE)
                .addComponent(lblMenuThoat)
                .addGap(20, 20, 20))
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMenuQLD)
                    .addComponent(lblMenuTraCuu)
                    .addComponent(lblMenuBaiTap)
                    .addComponent(lblMenuNhatKy)
                    .addComponent(lblMenuDoiMK)
                    .addComponent(lblMenuThoat))
                .addGap(10, 10, 10))
        );

        lblSectionTitle.setFont(new java.awt.Font("Segoe UI", 1, 13));
        lblSectionTitle.setText("TRA CỨU THÔNG TIN SINH VIÊN");

        lblMaSV.setText("Mã SV");

        lblHodem.setText("Họ đệm SV");

        lblTenSV.setText("Tên SV");

        lblTelSV.setText("Số điện thoại");

        lblEmailSV.setText("Email");

        btnTraCuu.setText("Tra cứu thông tin sinh viên");
        btnTraCuu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTraCuuActionPerformed(evt);
            }
        });

        btnLuu.setText("Lưu thông tin sinh viên");
        btnLuu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLuuActionPerformed(evt);
            }
        });

        tblSV.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã SV", "Họ đệm", "Tên SV", "Số điện thoại", "Email"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSV.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSVMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSV);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSectionTitle)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblMaSV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblHodem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblTenSV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblTelSV, javax.swing.GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE)
                                    .addComponent(lblEmailSV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtMaSV, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                    .addComponent(txtHodem)
                                    .addComponent(txtTenSV)
                                    .addComponent(txtTelSV)
                                    .addComponent(txtEmailSV)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnTraCuu)
                                .addGap(12, 12, 12)
                                .addComponent(btnLuu)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblHeader)
                .addGap(10, 10, 10)
                .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(lblSectionTitle)
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaSV)
                    .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHodem)
                    .addComponent(txtHodem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTenSV)
                    .addComponent(txtTenSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTelSV)
                    .addComponent(txtTelSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEmailSV)
                    .addComponent(txtEmailSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTraCuu)
                    .addComponent(btnLuu))
                .addGap(16, 16, 16)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTraCuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTraCuuActionPerformed
        controller.traCuuSV(
                txtMaSV.getText(),
                txtHodem.getText(),
                txtTenSV.getText(),
                txtTelSV.getText(),
                txtEmailSV.getText()
        );
    }//GEN-LAST:event_btnTraCuuActionPerformed

    private void btnLuuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLuuActionPerformed
        controller.luuThongTinSV(
                txtMaSV.getText(),
                txtHodem.getText(),
                txtTenSV.getText(),
                txtTelSV.getText(),
                txtEmailSV.getText()
        );
    }//GEN-LAST:event_btnLuuActionPerformed

    private void tblSVMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSVMouseClicked
        int row = tblSV.getSelectedRow();
        if (row >= 0) {
            txtMaSV.setText(String.valueOf(tblSV.getValueAt(row, 1)));
            txtHodem.setText(String.valueOf(tblSV.getValueAt(row, 2)));
            txtTenSV.setText(String.valueOf(tblSV.getValueAt(row, 3)));
            txtTelSV.setText(String.valueOf(tblSV.getValueAt(row, 4)));
            txtEmailSV.setText(String.valueOf(tblSV.getValueAt(row, 5)));
        }
    }//GEN-LAST:event_tblSVMouseClicked

    private void lblMenuThoatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMenuThoatMouseClicked
        dispose();
    }//GEN-LAST:event_lblMenuThoatMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new frmTraCuuSV().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLuu;
    private javax.swing.JButton btnTraCuu;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEmailSV;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblHodem;
    private javax.swing.JLabel lblMaSV;
    private javax.swing.JLabel lblMenuBaiTap;
    private javax.swing.JLabel lblMenuDoiMK;
    private javax.swing.JLabel lblMenuNhatKy;
    private javax.swing.JLabel lblMenuQLD;
    private javax.swing.JLabel lblMenuThoat;
    private javax.swing.JLabel lblMenuTraCuu;
    private javax.swing.JLabel lblSectionTitle;
    private javax.swing.JLabel lblTelSV;
    private javax.swing.JLabel lblTenSV;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JTable tblSV;
    private javax.swing.JTextField txtEmailSV;
    private javax.swing.JTextField txtHodem;
    private javax.swing.JTextField txtMaSV;
    private javax.swing.JTextField txtTelSV;
    private javax.swing.JTextField txtTenSV;
    // End of variables declaration//GEN-END:variables
}
