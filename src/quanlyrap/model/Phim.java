
package quanlyrap.model;
import java.io.Serializable;
public class Phim implements Serializable{
   private String maPhim , tenPhim , theLoai ;
   int thoiLuong;

    public Phim(String maPhim, String tenPhim, String theLoai, int thoiLuong) {
        this.maPhim = maPhim;
        this.tenPhim = tenPhim;
        this.theLoai = theLoai;
        this.thoiLuong = thoiLuong;
    }

    public String getMaPhim() {
        return maPhim;
    }

    public String getTenPhim() {
        return tenPhim;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public int getThoiLuong() {
        return thoiLuong;
    }

    public void setMaPhim(String maPhim) {
        this.maPhim = maPhim;
    }

    public void setTenPhim(String tenPhim) {
        this.tenPhim = tenPhim;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public void setThoiLuong(int thoiLuong) {
        this.thoiLuong = thoiLuong;
    }
   @Override
    public String toString() {
    return tenPhim;
}
}
