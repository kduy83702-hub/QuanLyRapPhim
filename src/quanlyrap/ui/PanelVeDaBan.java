
package quanlyrap.ui;
import quanlyrap.data.KhoDuLieu;
import quanlyrap.model.Ve;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
public class PanelVeDaBan extends javax.swing.JPanel {
  private static final DateTimeFormatter DINH_DANG_GIO = DateTimeFormatter.ofPattern("dd/MM HH:mm");
private static final DateTimeFormatter DINH_DANG_NGAY = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private KhoDuLieu kho;
    private DefaultTableModel moHinhBang;
    public PanelVeDaBan(KhoDuLieu kho) {
        this.kho = kho;
        initComponents();                      
        moHinhBang = new DefaultTableModel(
                new String[]{"Mã vé", "Phim", "Phòng", "Giờ chiếu", "Ghế", "Tổng tiền",
                    "Khách hàng", "SĐT", "Ngày bán", "Trạng thái"}, 0) {
            @Override
            public boolean isCellEditable(int hang, int cot) {
                return false;
            }
        };
        bang.setModel(moHinhBang);
        bang.setRowHeight(24);
        datDoRongCot();
        lamMoiDuLieu();
    }
    private void napLaiBang() {
        moHinhBang.setRowCount(0);
        String tuKhoa = txtTimKiem.getText().trim().toLowerCase();

        for (Ve v : kho.getDanhSachVe()) {
            boolean khop = tuKhoa.isEmpty()
                    || v.getMaVe().toLowerCase().contains(tuKhoa)
                    || v.getTenKhach().toLowerCase().contains(tuKhoa)
                    || v.getSoDienThoai().toLowerCase().contains(tuKhoa)
                    || v.getTenPhim().toLowerCase().contains(tuKhoa);
            if (!khop) {
                continue;      // vé không khớp thì bỏ qua
            }
            moHinhBang.addRow(new Object[]{
                v.getMaVe(),
                v.getTenPhim(),
                v.getTenPhong(),
                v.getGioChieu().format(DINH_DANG_GIO),
                v.getChuoiGhe(),
                dinhDangTien(v.getTongTien()),
                v.getTenKhach(),
                v.getSoDienThoai(),
                v.getThoiGianBan().format(DINH_DANG_NGAY),
                v.isDaHuy() ? "Đã hủy" : "Đã bán"
            });
        }
    }
    private void datDoRongCot() {
    // Thứ tự: Mã vé, Phim, Phòng, Giờ chiếu, Ghế, Tổng tiền, Khách hàng, SĐT, Ngày bán, Trạng thái
    int[] doRong = {60, 130, 70, 90, 80, 95, 120, 90, 90, 70};
    for (int i = 0; i < doRong.length; i++) {
        bang.getColumnModel().getColumn(i).setPreferredWidth(doRong[i]);
    }

    DefaultTableCellRenderer canGiua = new DefaultTableCellRenderer();
    canGiua.setHorizontalAlignment(SwingConstants.CENTER);
    DefaultTableCellRenderer canPhai = new DefaultTableCellRenderer();
    canPhai.setHorizontalAlignment(SwingConstants.RIGHT);

    int[] cotCanGiua = {0, 3, 8, 9};   // Mã vé, Giờ chiếu, Ngày bán, Trạng thái
    for (int cot : cotCanGiua) {
        bang.getColumnModel().getColumn(cot).setCellRenderer(canGiua);
    }
    bang.getColumnModel().getColumn(5).setCellRenderer(canPhai);   // Tổng tiền
    }
    private void huyVe() {
        int dong = bang.getSelectedRow();
        if (dong < 0) {
            baoLoi("Hãy chọn một vé trong bảng.");
            return;
        }
        String maVe = moHinhBang.getValueAt(dong, 0).toString();
        int traLoi = JOptionPane.showConfirmDialog(this,
                "Hủy vé " + maVe + "? Các ghế sẽ được trả về trạng thái trống.",
                "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (traLoi != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            kho.huyVe(maVe);
            napLaiBang();
        } catch (IllegalArgumentException e) {
            baoLoi(e.getMessage());
        }
    }
    private String dinhDangTien(long soTien) {
        return String.format("%,d", soTien).replace(',', '.') + " đ";
    }

    private void baoLoi(String noiDung) {
        JOptionPane.showMessageDialog(this, noiDung, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    public void lamMoiDuLieu(){
        napLaiBang();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnHuyVe = new javax.swing.JButton();
        JSrollPane1 = new javax.swing.JScrollPane();
        bang = new javax.swing.JTable();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Tìm theo mã vé, tên, sđt phim");

        txtTimKiem.addActionListener(this::txtTimKiemActionPerformed);

        btnHuyVe.setText("Hủy vé đã chọn");
        btnHuyVe.addActionListener(this::btnHuyVeActionPerformed);

        bang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã vé", "Phim", "Phòng", "Giờ chiếu", "Ghế", "Tổng tiền", "Khách hàng", "SĐT", "Ngày bán", "Trạng thái"
            }
        ));
        JSrollPane1.setViewportView(bang);
        if (bang.getColumnModel().getColumnCount() > 0) {
            bang.getColumnModel().getColumn(7).setHeaderValue("SĐT");
        }

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(btnHuyVe, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(331, Short.MAX_VALUE))
            .addComponent(JSrollPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                    .addComponent(btnHuyVe, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(JSrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnHuyVeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyVeActionPerformed
       huyVe();
    }//GEN-LAST:event_btnHuyVeActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        napLaiBang();
    }//GEN-LAST:event_txtTimKiemActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane JSrollPane1;
    private javax.swing.JTable bang;
    private javax.swing.JButton btnHuyVe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
