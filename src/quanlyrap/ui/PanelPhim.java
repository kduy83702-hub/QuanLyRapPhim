
package quanlyrap.ui;

import quanlyrap.data.KhoDuLieu;
import quanlyrap.model.Phim;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class PanelPhim extends javax.swing.JPanel {
    private DefaultTableModel moHinhBang;
    private final KhoDuLieu kho;
    public PanelPhim(KhoDuLieu kho) {
    this.kho = kho;
    initComponents();                      // dựng phần kéo thả
        // Tạo model bảng bằng code: cột cố định, không cho sửa trực tiếp trên bảng
       moHinhBang = new DefaultTableModel(
            new String[]{"Mã phim", "Tên phim", "Thể loại", "Thời lượng (phút)"}, 0) {
        @Override
        public boolean isCellEditable(int hang, int cot) {
            return false;
        }
    };
    bang.setModel(moHinhBang);
    bang.setRowHeight(24);
    napLaiBang();
    }
    private void napLaiBang() {
        moHinhBang.setRowCount(0);   // xóa hết dòng cũ
        for (Phim p : kho.getDanhSachPhim()) {
            moHinhBang.addRow(new Object[]{
                p.getMaPhim(), p.getTenPhim(), p.getTheLoai(), p.getThoiLuong()
        });
        }
       }
    private void chonDong() {
       int dong = bang.getSelectedRow();
        if (dong < 0) {
            return;
        }
        txtMaPhim.setText(moHinhBang.getValueAt(dong, 0).toString());
        txtTenPhim.setText(moHinhBang.getValueAt(dong, 1).toString());
        txtTheLoai.setText(moHinhBang.getValueAt(dong, 2).toString());
        txtThoiLuong.setText(moHinhBang.getValueAt(dong, 3).toString());
        txtMaPhim.setEditable(false); // đang sửa thì không cho đổi mã
    }
    private void lamMoiONhap() {
        txtMaPhim.setText("");
        txtTenPhim.setText("");
        txtTheLoai.setText("");
        txtThoiLuong.setText("");
        txtMaPhim.setEditable(true);
        bang.clearSelection();
    }
    private void themPhim() {
        try {
            int thoiLuong = Integer.parseInt(txtThoiLuong.getText().trim());
            kho.themPhim(txtMaPhim.getText().trim(), txtTenPhim.getText().trim(),
                    txtTheLoai.getText().trim(), thoiLuong);
            napLaiBang();
            lamMoiONhap();
        } catch (NumberFormatException e) {
            baoLoi("Thời lượng phải là số nguyên.");
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }
       private void suaPhim() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            baoLoi("Hãy chọn một phim trong bảng.");
            return;
        }
        String maPhim = moHinhBang.getValueAt(dong, 0).toString();
        try {
            int thoiLuong = Integer.parseInt(txtThoiLuong.getText().trim());
            kho.suaPhim(maPhim, txtTenPhim.getText().trim(),
                    txtTheLoai.getText().trim(), thoiLuong);
            napLaiBang();
            lamMoiONhap();
        } catch (NumberFormatException e) {
            baoLoi("Thời lượng phải là số nguyên.");
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }
       private void xoaPhim() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            baoLoi("Hãy chọn một phim trong bảng.");
            return;
        }
        String maPhim = moHinhBang.getValueAt(dong, 0).toString();
        int traLoi = JOptionPane.showConfirmDialog(this, "Xóa phim " + maPhim + "?",
                "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (traLoi != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            kho.xoaPhim(maPhim);
            napLaiBang();
            lamMoiONhap();
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }
       private void baoLoi(String noiDung) {
        JOptionPane.showMessageDialog(this, noiDung, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblMaPhim = new javax.swing.JLabel();
        lblTenPhim = new javax.swing.JLabel();
        lblTheLoai = new javax.swing.JLabel();
        lblThoiLuong = new javax.swing.JLabel();
        txtMaPhim = new javax.swing.JTextField();
        txtTenPhim = new javax.swing.JTextField();
        txtTheLoai = new javax.swing.JTextField();
        txtThoiLuong = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoiO = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        bang = new javax.swing.JTable();

        lblMaPhim.setText("Mã phim");

        lblTenPhim.setText("Tên phim");

        lblTheLoai.setText("Thể loại");

        lblThoiLuong.setText("Thời lượng(phút)");

        txtMaPhim.addActionListener(this::txtMaPhimActionPerformed);

        txtTenPhim.addActionListener(this::txtTenPhimActionPerformed);

        txtTheLoai.addActionListener(this::txtTheLoaiActionPerformed);

        txtThoiLuong.addActionListener(this::txtThoiLuongActionPerformed);

        btnThem.setText("Thêm");
        btnThem.addActionListener(this::btnThemActionPerformed);

        btnSua.setText("Sửa");
        btnSua.addActionListener(this::btnSuaActionPerformed);

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(this::btnXoaActionPerformed);

        btnLamMoiO.setText("Làm mới ô nhập");
        btnLamMoiO.addActionListener(this::btnLamMoiOActionPerformed);

        bang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã phim", "Tên phim", "Thể loại", "Thời lượng"
            }
        ));
        bang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(bang);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(lblMaPhim)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMaPhim, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTenPhim)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTenPhim, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTheLoai)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTheLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblThoiLuong)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtThoiLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(btnThem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSua)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnXoa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLamMoiO)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMaPhim)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtMaPhim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblTenPhim)
                        .addComponent(txtTenPhim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblTheLoai)
                        .addComponent(txtTheLoai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblThoiLuong)
                        .addComponent(txtThoiLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnLamMoiO))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtTheLoaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTheLoaiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTheLoaiActionPerformed

    private void txtTenPhimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTenPhimActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTenPhimActionPerformed

    private void txtThoiLuongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtThoiLuongActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtThoiLuongActionPerformed

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
     themPhim();
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
      suaPhim();
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
       xoaPhim();
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiOActionPerformed
      lamMoiONhap();
    }//GEN-LAST:event_btnLamMoiOActionPerformed

    private void txtMaPhimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaPhimActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaPhimActionPerformed

    private void bangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bangMouseClicked
       chonDong();
    }//GEN-LAST:event_bangMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bang;
    private javax.swing.JButton btnLamMoiO;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblMaPhim;
    private javax.swing.JLabel lblTenPhim;
    private javax.swing.JLabel lblTheLoai;
    private javax.swing.JLabel lblThoiLuong;
    private javax.swing.JTextField txtMaPhim;
    private javax.swing.JTextField txtTenPhim;
    private javax.swing.JTextField txtTheLoai;
    private javax.swing.JTextField txtThoiLuong;
    // End of variables declaration//GEN-END:variables

}
