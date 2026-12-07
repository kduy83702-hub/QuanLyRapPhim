
package quanlyrap.ui;
import quanlyrap.data.KhoDuLieu;
import quanlyrap.model.PhongChieu;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class PanelPhongChieu extends javax.swing.JPanel {

    private  KhoDuLieu kho ;
    private DefaultTableModel moHinhBang;
    public PanelPhongChieu(KhoDuLieu kho) {
         this.kho = kho;
     initComponents();                    

    // Tạo model bảng bằng code: cột cố định, không cho sửa trực tiếp trên bảng
    moHinhBang = new DefaultTableModel(
            new String[]{"Mã phòng", "Tên phòng", "Số hàng", "Ghế mỗi hàng", "Sức chứa"}, 0) {
        @Override
        public boolean isCellEditable(int hang, int cot) {
            return false;
        }
    };
    bang.setModel(moHinhBang);
    bang.setRowHeight(24);
    napLaiBang();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblMaPhong = new javax.swing.JLabel();
        lblTenPhong = new javax.swing.JLabel();
        lblSoHang = new javax.swing.JLabel();
        lblGheMoiHang = new javax.swing.JLabel();
        txtMaPhong = new javax.swing.JTextField();
        txtTenPhong = new javax.swing.JTextField();
        txtSoHang = new javax.swing.JTextField();
        txtGheMoiHang = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        bang = new javax.swing.JTable();

        lblMaPhong.setText("Mã phòng");

        lblTenPhong.setText("Tên phòng");

        lblSoHang.setText("Số hàng(1-20)");

        lblGheMoiHang.setText("Ghế mỗi hàng(1-30)");

        txtMaPhong.addActionListener(this::txtMaPhongActionPerformed);

        txtTenPhong.addActionListener(this::txtTenPhongActionPerformed);

        txtGheMoiHang.addActionListener(this::txtGheMoiHangActionPerformed);

        btnThem.setText("Thêm");
        btnThem.addActionListener(this::btnThemActionPerformed);

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(this::btnXoaActionPerformed);

        btnSua.setText("Sửa");
        btnSua.addActionListener(this::btnSuaActionPerformed);

        btnLamMoi.setText("Làm mới ô nhập");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);

        jScrollPane1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jScrollPane1MouseClicked(evt);
            }
        });

        bang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã phòng", "Tên phòng", "Số hàng", "Ghế mỗi hàng", "Sức chứa"
            }
        ));
        jScrollPane1.setViewportView(bang);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(btnThem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnXoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLamMoi))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblMaPhong)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMaPhong, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTenPhong)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTenPhong, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSoHang)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtSoHang, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblGheMoiHang)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtGheMoiHang, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1))
                .addContainerGap(46, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaPhong)
                    .addComponent(lblTenPhong)
                    .addComponent(lblSoHang)
                    .addComponent(lblGheMoiHang)
                    .addComponent(txtMaPhong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTenPhong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSoHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtGheMoiHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnXoa)
                    .addComponent(btnSua)
                    .addComponent(btnLamMoi))
                .addGap(28, 28, 28)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents
    private void napLaiBang() {
        moHinhBang.setRowCount(0);
        for (PhongChieu pc : kho.getDanhSachPhong()) {
            moHinhBang.addRow(new Object[]{
                pc.getMaPhong(), pc.getTenPhong(), pc.getSoHang(),
                pc.getSoCotMoiHang(), pc.getSucChua()
            });
        }
    }
    private void chonDong() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            return;
        }
        txtMaPhong.setText(moHinhBang.getValueAt(dong, 0).toString());
        txtTenPhong.setText(moHinhBang.getValueAt(dong, 1).toString());
        txtSoHang.setText(moHinhBang.getValueAt(dong, 2).toString());
        txtGheMoiHang.setText(moHinhBang.getValueAt(dong, 3).toString());
        txtMaPhong.setEditable(false); // đang sửa thì không cho đổi mã
    }
    private void lamMoiONhap() {
        txtMaPhong.setText("");
        txtTenPhong.setText("");
        txtSoHang.setText("");
        txtGheMoiHang.setText("");
        txtMaPhong.setEditable(true);
        bang.clearSelection();
    }
    private void themPhong() {
        try {
            int soHang = Integer.parseInt(txtSoHang.getText().trim());
            int soCot = Integer.parseInt(txtGheMoiHang.getText().trim());
            kho.themPhong(txtMaPhong.getText().trim(), txtTenPhong.getText().trim(), soHang, soCot);
            napLaiBang();
            lamMoiONhap();
        } catch (NumberFormatException e) {
            baoLoi("Số hàng và số ghế mỗi hàng phải là số nguyên.");
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }
    private void suaPhong() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            baoLoi("Hãy chọn một phòng trong bảng.");
            return;
        }
        String maPhong = moHinhBang.getValueAt(dong, 0).toString();
        try {
            int soHang = Integer.parseInt(txtSoHang.getText().trim());
            int soCot = Integer.parseInt(txtGheMoiHang.getText().trim());
            kho.suaPhong(maPhong, txtTenPhong.getText().trim(), soHang, soCot);
            napLaiBang();
            lamMoiONhap();
        } catch (NumberFormatException e) {
            baoLoi("Số hàng và số ghế mỗi hàng phải là số nguyên.");
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }
    private void xoaPhong() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            baoLoi("Hãy chọn một phòng trong bảng.");
            return;
        }
        String maPhong = moHinhBang.getValueAt(dong, 0).toString();
        int traLoi = JOptionPane.showConfirmDialog(this, "Xóa phòng " + maPhong + "?",
                "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (traLoi != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            kho.xoaPhong(maPhong);
            napLaiBang();
            lamMoiONhap();
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }
    private void baoLoi(String noiDung) {
        JOptionPane.showMessageDialog(this, noiDung, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    private void txtGheMoiHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtGheMoiHangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtGheMoiHangActionPerformed

    private void jScrollPane1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jScrollPane1MouseClicked
       chonDong();
    }//GEN-LAST:event_jScrollPane1MouseClicked

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        themPhong();
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        xoaPhong();
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        suaPhong();
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        lamMoiONhap();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void txtMaPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaPhongActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaPhongActionPerformed

    private void txtTenPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTenPhongActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTenPhongActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bang;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblGheMoiHang;
    private javax.swing.JLabel lblMaPhong;
    private javax.swing.JLabel lblSoHang;
    private javax.swing.JLabel lblTenPhong;
    private javax.swing.JTextField txtGheMoiHang;
    private javax.swing.JTextField txtMaPhong;
    private javax.swing.JTextField txtSoHang;
    private javax.swing.JTextField txtTenPhong;
    // End of variables declaration//GEN-END:variables
}
