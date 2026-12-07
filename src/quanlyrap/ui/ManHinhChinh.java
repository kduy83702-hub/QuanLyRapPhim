
package quanlyrap.ui;
import quanlyrap.data.KhoDuLieu;
public class ManHinhChinh extends javax.swing.JFrame {
    private static final String TEN_TEP = "rap.dat";
    private final KhoDuLieu kho = KhoDuLieu.docTuTep(TEN_TEP);
    private PanelSuatChieu panelSuatChieu;
    private PanelLichChieu panelLichChieu;
    private PanelBanVe panelBanVe;
    private PanelVeDaBan panelVeDaBan;
    private PanelThongKe panelThongKe;
    private static final java.util.logging.Logger logger =
        java.util.logging.Logger.getLogger(ManHinhChinh.class.getName());
    public ManHinhChinh() {
        initComponents();                    
        setSize(850, 500);                 
        setLocationRelativeTo(null);       

        panelSuatChieu = new PanelSuatChieu(kho);
        panelLichChieu = new PanelLichChieu(kho);
        panelBanVe = new PanelBanVe(kho);
        panelVeDaBan = new PanelVeDaBan(kho);
        panelThongKe = new PanelThongKe(kho);

        // Thêm 7 tab vào thanh tab
        cacTab.addTab("Phim", new PanelPhim(kho));
        cacTab.addTab("Phòng chiếu", new PanelPhongChieu(kho));
        cacTab.addTab("Suất chiếu", panelSuatChieu);
        cacTab.addTab("Lịch chiếu", panelLichChieu);
        cacTab.addTab("Bán vé", panelBanVe);
        cacTab.addTab("Vé đã bán", panelVeDaBan);
        cacTab.addTab("Thống kê", panelThongKe);

        // Chuyển sang tab nào thì nạp lại dữ liệu cho tab đó
        cacTab.addChangeListener(e -> {
            java.awt.Component tab = cacTab.getSelectedComponent();
            if (tab == panelSuatChieu) {
                panelSuatChieu.lamMoiDuLieu();
            } else if (tab == panelLichChieu) {
                panelLichChieu.lamMoiDuLieu();
            } else if (tab == panelBanVe) {
                panelBanVe.lamMoiDuLieu();
            } else if (tab == panelVeDaBan) {
                panelVeDaBan.lamMoiDuLieu();
            } else if (tab == panelThongKe) {
                panelThongKe.lamMoiDuLieu();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cacTab = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý bán vé và đặt chỗ xem phim");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cacTab, javax.swing.GroupLayout.PREFERRED_SIZE, 804, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(cacTab, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
      kho.luuRaTep(TEN_TEP);               // lưu dữ liệu trước khi thoát
        System.exit(0);
    }//GEN-LAST:event_formWindowClosing

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ManHinhChinh().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTabbedPane cacTab;
    // End of variables declaration//GEN-END:variables
}
