package quanlyrap.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Ve implements Serializable {
    private static final long serialVersionUID = 1L;

    private String maVe;
    private LichChieu lichChieu;            // vé của lịch chiếu nào (từ đó suy ra suất, phim, phòng, giờ)
    private ArrayList<int[]> viTriGhe;      // vị trí ghế: {hàng, cột}
    private long tongTien;
    private String tenKhach;
    private String soDienThoai;
    private LocalDateTime thoiGianBan;
    private boolean daHuy;

    public Ve(String maVe, LichChieu lichChieu, ArrayList<int[]> viTriGhe,
              long tongTien, String tenKhach, String soDienThoai) {
        this.maVe = maVe;
        this.lichChieu = lichChieu;
        this.viTriGhe = viTriGhe;
        this.tongTien = tongTien;
        this.tenKhach = tenKhach;
        this.soDienThoai = soDienThoai;
        this.thoiGianBan = LocalDateTime.now();
        this.daHuy = false;
    }

    public String getMaVe() {
        return maVe;
    }

    public LichChieu getLichChieu() {
        return lichChieu;
    }

    public ArrayList<int[]> getViTriGhe() {
        return viTriGhe;
    }

    public long getTongTien() {
        return tongTien;
    }

    public String getTenKhach() {
        return tenKhach;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public LocalDateTime getThoiGianBan() {
        return thoiGianBan;
    }

    public boolean isDaHuy() {
        return daHuy;
    }

    public void setDaHuy(boolean daHuy) {
        this.daHuy = daHuy;
    }

    // Các thông tin dưới đây KHÔNG lưu lại, chỉ lấy thông qua lichChieu
    public String getTenPhim() {
        return lichChieu.getPhim().getTenPhim();
    }

    public String getTenPhong() {
        return lichChieu.getPhongChieu().getTenPhong();
    }

    public LocalDateTime getGioChieu() {
        return lichChieu.getGioBatDau();
    }

    // Ghép tên các ghế: "A1, A2, B3"
    public String getChuoiGhe() {
        ArrayList<String> ten = new ArrayList<>();
        for (int[] p : viTriGhe) {
            ten.add(LichChieu.tenGhe(p[0], p[1]));
        }
        return String.join(", ", ten);
    }
}