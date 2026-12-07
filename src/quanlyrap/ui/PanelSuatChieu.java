package quanlyrap.ui;

import quanlyrap.data.KhoDuLieu;
import quanlyrap.model.SuatChieu;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class PanelSuatChieu extends javax.swing.JPanel {
    private static final DateTimeFormatter DINH_DANG_GIO = DateTimeFormatter.ofPattern("HH:mm");
    private KhoDuLieu kho;
    private DefaultTableModel moHinhBang;

    public PanelSuatChieu(KhoDuLieu kho) {
        this.kho = kho;
        initComponents();                    

        moHinhBang = new DefaultTableModel(
                new String[]{"Mã suất", "Tên suất", "Giờ bắt đầu"}, 0) {
            @Override
            public boolean isCellEditable(int hang, int cot) {
                return false;
            }
        };
        bang.setModel(moHinhBang);
        bang.setRowHeight(24);
        napLaiBang();
    }
    public void lamMoiDuLieu() {
        napLaiBang();
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtTenSuat = new javax.swing.JTextField();
        txtGioBatDau = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        bang = new javax.swing.JTable();

        jLabel1.setText("Tên suất:");

        jLabel2.setText("Giờ bắt đầu(HH:mm):");

        btnThem.setText("Thêm");
        btnThem.addActionListener(this::btnThemActionPerformed);

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(this::btnXoaActionPerformed);

        btnSua.setText("Sửa");
        btnSua.addActionListener(this::btnSuaActionPerformed);

        btnLamMoi.setText("Làm mới ô nhập");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);

        bang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã suất", "Tên suất", "Giờ bắt đầu"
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTenSuat, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnThem)
                                .addGap(31, 31, 31)
                                .addComponent(btnXoa)
                                .addGap(38, 38, 38)
                                .addComponent(btnSua)
                                .addGap(40, 40, 40)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtGioBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnLamMoi)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 786, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(txtTenSuat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtGioBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnXoa)
                    .addComponent(btnSua)
                    .addComponent(btnLamMoi))
                .addGap(26, 26, 26)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(43, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        themSuat();
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        xoaSuat();
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
         suaSuat();
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        lamMoiONhap();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void bangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bangMouseClicked
         chonDong();
    }//GEN-LAST:event_bangMouseClicked

     private void napLaiBang() {
        moHinhBang.setRowCount(0);
        for (SuatChieu s : kho.getDanhSachSuat()) {
            moHinhBang.addRow(new Object[]{
                s.getMaSuat(), s.getTenSuat(), s.getGioBatDau().format(DINH_DANG_GIO)
            });
        }
    }
     private void chonDong() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            return;
        }
        txtTenSuat.setText(moHinhBang.getValueAt(dong, 1).toString());
        txtGioBatDau.setText(moHinhBang.getValueAt(dong, 2).toString());
    }

    private void lamMoiONhap() {
        txtTenSuat.setText("");
        txtGioBatDau.setText("");
        bang.clearSelection();
    }

    private void themSuat() {
        try {
            LocalTime gio = LocalTime.parse(txtGioBatDau.getText().trim(), DINH_DANG_GIO);
            kho.themSuat(txtTenSuat.getText().trim(), gio);
            napLaiBang();
            lamMoiONhap();
        } catch (DateTimeParseException e) {
            baoLoi("Giờ bắt đầu phải có dạng HH:mm, ví dụ 19:30.");
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }

    private void suaSuat() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            baoLoi("Hãy chọn một suất trong bảng.");
            return;
        }
        String maSuat = moHinhBang.getValueAt(dong, 0).toString();
        try {
            LocalTime gio = LocalTime.parse(txtGioBatDau.getText().trim(), DINH_DANG_GIO);
            kho.suaSuat(maSuat, txtTenSuat.getText().trim(), gio);
            napLaiBang();
            lamMoiONhap();
        } catch (DateTimeParseException e) {
            baoLoi("Giờ bắt đầu phải có dạng HH:mm, ví dụ 19:30.");
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }

    private void xoaSuat() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            baoLoi("Hãy chọn một suất trong bảng.");
            return;
        }
        String maSuat = moHinhBang.getValueAt(dong, 0).toString();
        int traLoi = JOptionPane.showConfirmDialog(this, "Xóa suất " + maSuat + "?",
                "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (traLoi != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            kho.xoaSuat(maSuat);
            napLaiBang();
            lamMoiONhap();
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }

    private void baoLoi(String noiDung) {
        JOptionPane.showMessageDialog(this, noiDung, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bang;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtGioBatDau;
    private javax.swing.JTextField txtTenSuat;
    // End of variables declaration//GEN-END:variables
}
