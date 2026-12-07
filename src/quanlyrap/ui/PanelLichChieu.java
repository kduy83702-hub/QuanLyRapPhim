
package quanlyrap.ui;
import quanlyrap.data.KhoDuLieu;
import quanlyrap.model.LichChieu;
import quanlyrap.model.Phim;
import quanlyrap.model.PhongChieu;
import quanlyrap.model.SuatChieu;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class PanelLichChieu extends javax.swing.JPanel {
    private static final DateTimeFormatter DINH_DANG_NGAY = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DINH_DANG_GIO = DateTimeFormatter.ofPattern("HH:mm");

    private KhoDuLieu kho;
    private DefaultTableModel moHinhBang;

    public PanelLichChieu(KhoDuLieu kho) {
        this.kho = kho;
        initComponents();   

        moHinhBang = new DefaultTableModel(
                new String[]{"Mã lịch", "Ngày chiếu", "Suất", "Giờ", "Phim", "Phòng",
                    "Giá vé", "Đã bán / Tổng ghế"}, 0) {
            @Override
            public boolean isCellEditable(int hang, int cot) {
                return false;
            }
        };
        bang.setModel(moHinhBang);
        bang.setRowHeight(24);

        // Giá trị gợi ý cho hai ô nhập
        txtNgayChieu.setText(LocalDate.now().plusDays(1).format(DINH_DANG_NGAY));
        txtGiaVe.setText("90000");  

        lamMoiDuLieu();
    }
    public void lamMoiDuLieu() {
        napLaiOChon();
        napLaiBang();
    }
     private void napLaiOChon() {
        SuatChieu suatDangChon = (SuatChieu) cbSuat.getSelectedItem();
        Phim phimDangChon = (Phim) cbPhim.getSelectedItem();
        PhongChieu phongDangChon = (PhongChieu) cbPhong.getSelectedItem();

        cbSuat.removeAllItems();
        for (SuatChieu s : kho.getDanhSachSuat()) {
            cbSuat.addItem(s);
            if (suatDangChon != null && s.getMaSuat().equals(suatDangChon.getMaSuat())) {
             cbSuat.setSelectedItem(s);
         }
        }

        cbPhim.removeAllItems();
        for (Phim p : kho.getDanhSachPhim()) {
            cbPhim.addItem(p);
            if (phimDangChon != null && p.getMaPhim().equals(phimDangChon.getMaPhim())) {
                cbPhim.setSelectedItem(p);
            }
        }

        cbPhong.removeAllItems();
        for (PhongChieu pc : kho.getDanhSachPhong()) {
            cbPhong.addItem(pc);
            if (phongDangChon != null && pc.getMaPhong().equals(phongDangChon.getMaPhong())) {
                cbPhong.setSelectedItem(pc);
            }
        }
     }
     private void napLaiBang() {
        moHinhBang.setRowCount(0);
        for (LichChieu l : kho.getDanhSachLich()) {
            moHinhBang.addRow(new Object[]{
                l.getMaLich(),
                l.getNgayChieu().format(DINH_DANG_NGAY),
                l.getSuat().getTenSuat(),
                l.getSuat().getGioBatDau().format(DINH_DANG_GIO),
                l.getPhim().getTenPhim(),
                l.getPhongChieu().getTenPhong(),
                l.getGiaVe(),
                l.demGheDaBan() + " / " + l.tongSoGhe()
            });
        }
    }
     private void themLich() {
        SuatChieu suat = (SuatChieu) cbSuat.getSelectedItem();
        Phim phim = (Phim) cbPhim.getSelectedItem();
        PhongChieu phong = (PhongChieu) cbPhong.getSelectedItem();
        if (suat == null || phim == null || phong == null) {
            baoLoi("Cần có ít nhất một suất, một phim và một phòng chiếu.");
            return;
        }
        try {
            LocalDate ngay = LocalDate.parse(txtNgayChieu.getText().trim(), DINH_DANG_NGAY);
            int giaVe = Integer.parseInt(txtGiaVe.getText().trim());
            kho.themLich(suat.getMaSuat(), phim.getMaPhim(), phong.getMaPhong(), ngay, giaVe);
            napLaiBang();
        } catch (DateTimeParseException e) {
            baoLoi("Ngày chiếu phải có dạng dd/MM/yyyy, ví dụ 30/10/2026.");
        } catch (NumberFormatException e) {
            baoLoi("Giá vé phải là số nguyên.");
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }

    private void xoaLich() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            baoLoi("Hãy chọn một lịch chiếu trong bảng.");
            return;
        }
        String maLich = moHinhBang.getValueAt(dong, 0).toString();
        int traLoi = JOptionPane.showConfirmDialog(this, "Xóa lịch chiếu " + maLich + "?",
                "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (traLoi != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            kho.xoaLich(maLich);
            napLaiBang();
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }

    private void baoLoi(String noiDung) {
        JOptionPane.showMessageDialog(this, noiDung, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cbSuat = new javax.swing.JComboBox<>();
        cbPhim = new javax.swing.JComboBox<>();
        cbPhong = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtNgayChieu = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtGiaVe = new javax.swing.JTextField();
        btnThemLich = new javax.swing.JButton();
        btnXoaLich = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        bang = new javax.swing.JTable();

        jLabel1.setText("Suất chiếu: ");

        jLabel2.setText("Phim");

        jLabel3.setText("Phòng");

        jLabel4.setText("Ngày chiếu(dd/MM/yyyy):");

        jLabel5.setText("Giá vé(đ):");

        btnThemLich.setText("Thêm lịch chiếu");
        btnThemLich.addActionListener(this::btnThemLichActionPerformed);

        btnXoaLich.setText("Xóa lịch chiếu");
        btnXoaLich.addActionListener(this::btnXoaLichActionPerformed);

        bang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã lịch", "Ngày chiếu", "Suất ", "Giờ", "Phim", "Phòng", "Giá vé", "Đã bán/ Tổng ghế"
            }
        ));
        jScrollPane1.setViewportView(bang);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(2, 2, 2)
                        .addComponent(cbSuat, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(cbPhim, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnThemLich)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnXoaLich))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNgayChieu, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(29, 29, 29)
                        .addComponent(jLabel5)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cbPhong, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(txtGiaVe, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(132, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(cbSuat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbPhim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbPhong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtNgayChieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(txtGiaVe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThemLich)
                    .addComponent(btnXoaLich))
                .addGap(33, 33, 33)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemLichActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemLichActionPerformed
        themLich();
    }//GEN-LAST:event_btnThemLichActionPerformed

    private void btnXoaLichActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaLichActionPerformed
        xoaLich();
    }//GEN-LAST:event_btnXoaLichActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bang;
    private javax.swing.JButton btnThemLich;
    private javax.swing.JButton btnXoaLich;
    private javax.swing.JComboBox<Phim> cbPhim;
    private javax.swing.JComboBox<PhongChieu> cbPhong;
    private javax.swing.JComboBox<SuatChieu> cbSuat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtGiaVe;
    private javax.swing.JTextField txtNgayChieu;
    // End of variables declaration//GEN-END:variables
}
