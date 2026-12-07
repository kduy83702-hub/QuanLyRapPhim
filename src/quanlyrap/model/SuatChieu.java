package quanlyrap.model;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Suất chiếu = một khung giờ trong ngày. Không liên quan gì đến phim hay phòng. */
public class SuatChieu implements Serializable {
    private static final long serialVersionUID = 1L;

    private String maSuat;       
    private String tenSuat;       
    private LocalTime gioBatDau;  

    public SuatChieu(String maSuat, String tenSuat, LocalTime gioBatDau) {
        this.maSuat = maSuat;
        this.tenSuat = tenSuat;
        this.gioBatDau = gioBatDau;
    }

    public String getMaSuat() {
        return maSuat;
    }

    public String getTenSuat() {
        return tenSuat;
    }

    public LocalTime getGioBatDau() {
        return gioBatDau;
    }

    public void setTenSuat(String tenSuat) {
        this.tenSuat = tenSuat;
    }

    public void setGioBatDau(LocalTime gioBatDau) {
        this.gioBatDau = gioBatDau;
    }

    @Override
    public String toString() {
        return tenSuat + " (" + gioBatDau.format(DateTimeFormatter.ofPattern("HH:mm")) + ")";
    }
}