
package quanlyrap.ui;
import quanlyrap.data.KhoDuLieu;
import quanlyrap.model.SuatChieu;
import quanlyrap.model.Ve;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import quanlyrap.model.LichChieu;
public class PanelBanVe extends javax.swing.JPanel {
    private static final Color MAU_TRONG = new Color(236, 236, 236);
    private static final Color MAU_CHON = new Color(76, 175, 80);
    private static final Color MAU_DA_BAN = new Color(229, 115, 115);

    private KhoDuLieu kho;
    private LichChieu lichHienTai;     // lịch chiếu đang xem
    private JButton[][] nutGhe;        // lưới nút ghế (mảng hai chiều)
    private boolean[][] dangChon;      // ghế nào đang được chọn
    private boolean dangNap = false;   // cờ: đang nạp ô chọn thì không vẽ lại sơ đồ

    public PanelBanVe(KhoDuLieu kho) {
        this.kho = kho;
        initComponents();                   

        // Màu của ba nhãn chú thích lấy theo màu ghế
        lblTrong.setBackground(MAU_TRONG);
        lblDangChon.setBackground(MAU_CHON);
        lblDaBan.setBackground(MAU_DA_BAN);

        lamMoiDuLieu();
    }
    public void lamMoiDuLieu() {
        napLaiOChonLich();
        veSoDoGhe();
    }
    private void napLaiOChonLich() {
        LichChieu truoc = (LichChieu) cbSuat.getSelectedItem();
        dangNap = true;
        cbSuat.removeAllItems();
        for (LichChieu l : kho.getDanhSachLich()) {
            cbSuat.addItem(l);
            if (truoc != null && l.getMaLich().equals(truoc.getMaLich())) {
                cbSuat.setSelectedItem(l);
            }
        }
        dangNap = false;
    }
    private void veSoDoGhe() {
       pnlGhe.removeAll();
        lichHienTai = (LichChieu) cbSuat.getSelectedItem();

        if (lichHienTai == null) {
            nutGhe = null;
            dangChon = null;
            lblThongTin.setText("Chưa có lịch chiếu. Hãy thêm ở tab Lịch chiếu.");
            capNhatTomTat();
            pnlGhe.revalidate();
            pnlGhe.repaint();
            return;
        }

        int soHang = lichHienTai.getSoHang();
        int soCot = lichHienTai.getSoCot();
        lblThongTin.setText("Giá vé: " + dinhDangTien(lichHienTai.getGiaVe()) + "  |  Đã bán "
                + lichHienTai.demGheDaBan() + "/" + lichHienTai.tongSoGhe() + " ghế");

        pnlGhe.setLayout(new GridLayout(soHang, soCot, 5, 5));
        nutGhe = new JButton[soHang][soCot];
        dangChon = new boolean[soHang][soCot];

        for (int i = 0; i < soHang; i++) {
            for (int j = 0; j < soCot; j++) {
                JButton nut = new JButton(LichChieu.tenGhe(i, j));
                nut.setMargin(new Insets(4, 2, 4, 2));
                nut.setOpaque(true);
                nut.setFocusPainted(false);

                if (lichHienTai.daBanGhe(i, j)) {
                    nut.setBackground(MAU_DA_BAN);
                    nut.setEnabled(false);          // ghế đã bán không bấm được
                } else {
                    nut.setBackground(MAU_TRONG);
                    final int hang = i;
                    final int cot = j;
                    nut.addActionListener(e -> chonGhe(hang, cot));
                }
                nutGhe[i][j] = nut;
                pnlGhe.add(nut);
            }
        }
        capNhatTomTat();
        pnlGhe.revalidate();
        pnlGhe.repaint();
       }
        private void chonGhe(int hang, int cot) {
        dangChon[hang][cot] = !dangChon[hang][cot];
        nutGhe[hang][cot].setBackground(dangChon[hang][cot] ? MAU_CHON : MAU_TRONG);
        capNhatTomTat();
        }
        private ArrayList<int[]> layGheDangChon() {
        ArrayList<int[]> ds = new ArrayList<>();
        if (dangChon == null) {
            return ds;
        }
        for (int i = 0; i < dangChon.length; i++) {
            for (int j = 0; j < dangChon[i].length; j++) {
                if (dangChon[i][j]) {
                    ds.add(new int[]{i, j});
                }
            }
        }
        return ds;
    }
     private void capNhatTomTat() {
        ArrayList<int[]> ds = layGheDangChon();
        if (lichHienTai == null || ds.isEmpty()) {
            lblGheChon.setText("Ghế chọn: (chưa chọn)");
            lblTongTien.setText("Tổng tiền: 0 đ");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int[] p : ds) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(LichChieu.tenGhe(p[0], p[1]));
        }
        long tongTien = (long) lichHienTai.getGiaVe() * ds.size();
        lblGheChon.setText("<html>Ghế chọn (" + ds.size() + "): " + sb + "</html>");
        lblTongTien.setText("Tổng tiền: " + dinhDangTien(tongTien));
    }
     private void xacNhanBanVe() {
        if (lichHienTai == null) {
            baoLoi("Chưa có lịch chiếu để bán vé.");
            return;
        }
        ArrayList<int[]> ds = layGheDangChon();
        if (ds.isEmpty()) {
            baoLoi("Hãy chọn ít nhất một ghế.");
            return;
        }
        if (txtTenKhach.getText().trim().isEmpty()) {
            baoLoi("Hãy nhập tên khách hàng.");
            return;
        }

        int traLoi = JOptionPane.showConfirmDialog(this,
                "Bán " + ds.size() + " vé cho khách \"" + txtTenKhach.getText().trim() + "\"?\n"
                + lblTongTien.getText(), "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (traLoi != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            Ve ve = kho.banVe(lichHienTai.getMaLich(), ds,
                    txtTenKhach.getText(), txtSoDienThoai.getText());
            JOptionPane.showMessageDialog(this,
                    "Bán vé thành công!\nMã vé: " + ve.getMaVe()
                    + "\nGhế: " + ve.getChuoiGhe()
                    + "\nTổng tiền: " + dinhDangTien(ve.getTongTien()),
                    "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            txtTenKhach.setText("");
            txtSoDienThoai.setText("");
            veSoDoGhe();       // vẽ lại: ghế vừa bán chuyển sang màu đỏ
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
            veSoDoGhe();
        }
    }

    // 180000 -> "180.000 đ"
    private String dinhDangTien(long soTien) {
        return String.format("%,d", soTien).replace(',', '.') + " đ";
    }

     private void baoLoi(String noiDung) {
        JOptionPane.showMessageDialog(this, noiDung, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblSuatChieu = new javax.swing.JLabel();
        cbSuat = new javax.swing.JComboBox<>();
        lblManHinh = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlGhe = new javax.swing.JPanel();
        lblTenKhach = new javax.swing.JLabel();
        txtTenKhach = new javax.swing.JTextField();
        lblSoDienThoai = new javax.swing.JLabel();
        txtSoDienThoai = new javax.swing.JTextField();
        lblGheChon = new javax.swing.JLabel();
        lblTongTien = new javax.swing.JLabel();
        lblTrong = new javax.swing.JLabel();
        lblDangChon = new javax.swing.JLabel();
        lblDaBan = new javax.swing.JLabel();
        lblThongTin = new javax.swing.JLabel();
        btnXacNhan = new javax.swing.JButton();
        btnBoChon = new javax.swing.JButton();

        setForeground(new java.awt.Color(51, 255, 102));

        lblSuatChieu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSuatChieu.setText("Suất chiếu");

        cbSuat.addActionListener(this::cbSuatActionPerformed);

        lblManHinh.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblManHinh.setText("MÀN HÌNH");

        javax.swing.GroupLayout pnlGheLayout = new javax.swing.GroupLayout(pnlGhe);
        pnlGhe.setLayout(pnlGheLayout);
        pnlGheLayout.setHorizontalGroup(
            pnlGheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 538, Short.MAX_VALUE)
        );
        pnlGheLayout.setVerticalGroup(
            pnlGheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 211, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(pnlGhe);

        lblTenKhach.setText("Tên khách hàng");

        lblSoDienThoai.setText("Số điện thoại");

        lblGheChon.setText("Ghế đã chọn");

        lblTongTien.setText("Tổng tiền");

        lblTrong.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTrong.setText("Trống");
        lblTrong.setOpaque(true);

        lblDangChon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDangChon.setText("Đang chọn ");
        lblDangChon.setOpaque(true);

        lblDaBan.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDaBan.setText("Đã bán");
        lblDaBan.setOpaque(true);

        lblThongTin.setText("jLabel1");

        btnXacNhan.setText("Xác nhận bán vé");
        btnXacNhan.addActionListener(this::btnXacNhanActionPerformed);

        btnBoChon.setText("Bỏ chọn tất cả");
        btnBoChon.addActionListener(this::btnBoChonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblTrong, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(31, 31, 31)
                                    .addComponent(lblDangChon, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(26, 26, 26)
                                    .addComponent(lblDaBan, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(lblThongTin, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(235, 235, 235))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(lblSuatChieu)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbSuat, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(157, 157, 157)))
                    .addComponent(lblManHinh, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 69, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTenKhach, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTenKhach)
                    .addComponent(lblSoDienThoai)
                    .addComponent(txtSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblGheChon)
                    .addComponent(lblTongTien)
                    .addComponent(btnXacNhan, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBoChon, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(cbSuat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSuatChieu))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblThongTin)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblManHinh, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblSoDienThoai)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lblGheChon)
                                .addGap(18, 18, 18)
                                .addComponent(lblTongTien)
                                .addGap(32, 32, 32)
                                .addComponent(btnXacNhan))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btnBoChon)
                                .addComponent(lblDaBan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblDangChon, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblTrong, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(lblTenKhach)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTenKhach, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {lblDaBan, lblDangChon, lblTrong});

    }// </editor-fold>//GEN-END:initComponents

    private void cbSuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbSuatActionPerformed
         if (!dangNap) {
            veSoDoGhe();
         }
    }//GEN-LAST:event_cbSuatActionPerformed

    private void btnXacNhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXacNhanActionPerformed
         xacNhanBanVe();
    }//GEN-LAST:event_btnXacNhanActionPerformed

    private void btnBoChonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBoChonActionPerformed
       veSoDoGhe(); 
    }//GEN-LAST:event_btnBoChonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBoChon;
    private javax.swing.JButton btnXacNhan;
    private javax.swing.JComboBox<LichChieu> cbSuat;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDaBan;
    private javax.swing.JLabel lblDangChon;
    private javax.swing.JLabel lblGheChon;
    private javax.swing.JLabel lblManHinh;
    private javax.swing.JLabel lblSoDienThoai;
    private javax.swing.JLabel lblSuatChieu;
    private javax.swing.JLabel lblTenKhach;
    private javax.swing.JLabel lblThongTin;
    private javax.swing.JLabel lblTongTien;
    private javax.swing.JLabel lblTrong;
    private javax.swing.JPanel pnlGhe;
    private javax.swing.JTextField txtSoDienThoai;
    private javax.swing.JTextField txtTenKhach;
    // End of variables declaration//GEN-END:variables
}
