/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package quanlyrap.ui;
import quanlyrap.data.KhoDuLieu;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
public class PanelThongKe extends javax.swing.JPanel {
    private static final DateTimeFormatter DINH_DANG_NGAY = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private KhoDuLieu kho;
    private DefaultTableModel moHinhPhim;
    private DefaultTableModel moHinhNgay;
    public PanelThongKe(KhoDuLieu kho) {
        this.kho = kho;
        initComponents();                      

        moHinhPhim = taoMoHinh("Phim", "Số ghế đã bán", "Doanh thu");
        moHinhNgay = taoMoHinh("Ngày bán", "Số ghế đã bán", "Doanh thu");
        bangPhim.setModel(moHinhPhim);
        bangNgay.setModel(moHinhNgay);
        bangPhim.setRowHeight(24);
        bangNgay.setRowHeight(24);
        lamMoiDuLieu();
    }
     public void lamMoiDuLieu() {
        lblDoanhThu.setText("Tổng doanh thu: " + dinhDangTien(kho.tongDoanhThu()));
        lblSoGhe.setText("Tổng số ghế đã bán: " + kho.tongGheDaBan());
        lblSoVeHuy.setText("Số vé đã hủy: " + kho.demVeDaHuy());

        moHinhPhim.setRowCount(0);
        for (Map.Entry<String, long[]> dong : kho.doanhThuTheoPhim().entrySet()) {
            moHinhPhim.addRow(new Object[]{
                dong.getKey(), dong.getValue()[0], dinhDangTien(dong.getValue()[1])
            });
        }

        moHinhNgay.setRowCount(0);
        for (Map.Entry<LocalDate, long[]> dong : kho.doanhThuTheoNgay().entrySet()) {
            moHinhNgay.addRow(new Object[]{
                dong.getKey().format(DINH_DANG_NGAY), dong.getValue()[0],
                dinhDangTien(dong.getValue()[1])
            });
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDoanhThu = new javax.swing.JLabel();
        lblSoGhe = new javax.swing.JLabel();
        lblSoVeHuy = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        bangPhim = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        bangNgay = new javax.swing.JTable();

        lblDoanhThu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblDoanhThu.setText("Tổng danh thu");

        lblSoGhe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSoGhe.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSoGhe.setText("Tổng số ghế đã bán");

        lblSoVeHuy.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSoVeHuy.setText("Số vé đã hủy");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("Doanh thu theo phim");

        bangPhim.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Phim", "Số ghế đã bán", "Doanh thu"
            }
        ));
        jScrollPane1.setViewportView(bangPhim);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Doanh thu theo ngày");

        bangNgay.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Ngày bán", "Số ghế đã bán", "Doanh thu"
            }
        ));
        jScrollPane2.setViewportView(bangNgay);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(39, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblDoanhThu)
                        .addGap(80, 80, 80)
                        .addComponent(lblSoGhe)
                        .addGap(56, 56, 56)
                        .addComponent(lblSoVeHuy)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jLabel7, jLabel8});

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSoGhe)
                    .addComponent(lblSoVeHuy))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(62, Short.MAX_VALUE))
        );

        layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {lblDoanhThu, lblSoGhe, lblSoVeHuy});

        layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jLabel7, jLabel8});

    }// </editor-fold>//GEN-END:initComponents
    private DefaultTableModel taoMoHinh(String... cacCot) {
        return new DefaultTableModel(cacCot, 0) {
            @Override
            public boolean isCellEditable(int hang, int cot) {
                return false;
            }
        };
    }
    private String dinhDangTien(long soTien) {
        return String.format("%,d", soTien).replace(',', '.') + " đ";
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable bangNgay;
    private javax.swing.JTable bangPhim;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblDoanhThu;
    private javax.swing.JLabel lblSoGhe;
    private javax.swing.JLabel lblSoVeHuy;
    // End of variables declaration//GEN-END:variables
}
