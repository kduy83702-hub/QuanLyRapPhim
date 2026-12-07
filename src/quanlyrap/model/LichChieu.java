package quanlyrap.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class LichChieu implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int PHUT_DON_PHONG = 15;   // thời gian dọn phòng giữa hai buổi chiếu

    private String maLich;             
    private LocalDate ngayChieu;
    private SuatChieu suat;            
    private Phim phim;                
    private PhongChieu phongChieu;      
    private int giaVe;
    private boolean[][] daBan;         
    public LichChieu(String maLich, LocalDate ngayChieu, SuatChieu suat,
                     Phim phim, PhongChieu phongChieu, int giaVe) {
        this.maLich = maLich;
        this.ngayChieu = ngayChieu;
        this.suat = suat;
        this.phim = phim;
        this.phongChieu = phongChieu;
        this.giaVe = giaVe;
        // kích thước sơ đồ ghế lấy từ phòng chiếu
        this.daBan = new boolean[phongChieu.getSoHang()][phongChieu.getSoCotMoiHang()];
    }

    public String getMaLich() {
        return maLich;
    }

    public LocalDate getNgayChieu() {
        return ngayChieu;
    }

    public SuatChieu getSuat() {
        return suat;
    }

    public Phim getPhim() {
        return phim;
    }

    public PhongChieu getPhongChieu() {
        return phongChieu;
    }

    public int getGiaVe() {
        return giaVe;
    }

    // Giờ bắt đầu thật = ngày chiếu + giờ của suất
    public LocalDateTime getGioBatDau() {
        return LocalDateTime.of(ngayChieu, suat.getGioBatDau());
    }

    // Giờ kết thúc = giờ bắt đầu + thời lượng phim + thời gian dọn phòng
    public LocalDateTime getGioKetThuc() {
        return getGioBatDau().plusMinutes(phim.getThoiLuong() + PHUT_DON_PHONG);
    }

    // Hai lịch trùng nhau khi cùng phòng và khoảng thời gian chồng nhau
    public boolean trungGioVoi(LichChieu khac) {
        if (!this.phongChieu.getMaPhong().equals(khac.phongChieu.getMaPhong())) {
            return false;
        }
        return this.getGioBatDau().isBefore(khac.getGioKetThuc())
                && khac.getGioBatDau().isBefore(this.getGioKetThuc());
    }

    // Sơ đồ ghế 

    public int getSoHang() {
        return daBan.length;
    }

    public int getSoCot() {
        return daBan[0].length;
    }

    public boolean daBanGhe(int hang, int cot) {
        return daBan[hang][cot];
    }

    public void datGhe(int hang, int cot, boolean trangThai) {
        daBan[hang][cot] = trangThai;
    }

    public int demGheDaBan() {
        int dem = 0;
        for (int i = 0; i < daBan.length; i++) {
            for (int j = 0; j < daBan[i].length; j++) {
                if (daBan[i][j]) {
                    dem++;
                }
            }
        }
        return dem;
    }

    public int tongSoGhe() {
        return getSoHang() * getSoCot();
    }

    // (0,0) -> "A1", (1,2) -> "B3"
    public static String tenGhe(int hang, int cot) {
        return "" + (char) ('A' + hang) + (cot + 1);
    }

    @Override
    public String toString() {
        return maLich + " | " + phim.getTenPhim() + " | " + phongChieu.getTenPhong() + " | "
                + getGioBatDau().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}