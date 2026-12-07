package quanlyrap.model;
import java.io.Serializable;
public class PhongChieu implements Serializable {
    private String maPhong ,tenPhong ;
    private int soHang , soCotMoiHang;

    public PhongChieu(String maPhong, String tenPhong, int soHang, int soCotMoiHang) {
        this.maPhong = maPhong;
        this.tenPhong = tenPhong;
        this.soHang = soHang;
        this.soCotMoiHang = soCotMoiHang;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public String getTenPhong() {
        return tenPhong;
    }

    public int getSoHang() {
        return soHang;
    }

    public int getSoCotMoiHang() {
        return soCotMoiHang;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public void setTenPhong(String tenPhong) {
        this.tenPhong = tenPhong;
    }

    public void setSoHang(int soHang) {
        this.soHang = soHang;
    }

    public void setSoCotMoiHang(int soCotMoiHang) {
        this.soCotMoiHang = soCotMoiHang;
    }
    public int getSucChua() {
        return soHang * soCotMoiHang;
    }
     @Override
    public String toString() {
        return tenPhong + " (" + getSucChua() + " ghe)";
    }
}
