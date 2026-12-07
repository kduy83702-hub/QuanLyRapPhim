package quanlyrap;
import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import quanlyrap.data.KhoDuLieu;
import quanlyrap.model.Phim;
import quanlyrap.model.PhongChieu;
import quanlyrap.model.SuatChieu;
import quanlyrap.model.Ve;
import quanlyrap.ui.PanelPhim;
import quanlyrap.ui.ManHinhChinh;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManHinhChinh().setVisible(true));
    }
}
