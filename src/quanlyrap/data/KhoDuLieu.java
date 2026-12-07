package quanlyrap.data;

import quanlyrap.model.LichChieu;
import quanlyrap.model.Phim;
import quanlyrap.model.PhongChieu;
import quanlyrap.model.SuatChieu;
import quanlyrap.model.Ve;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
public class KhoDuLieu implements Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<Phim> danhSachPhim = new ArrayList<>();
    private ArrayList<PhongChieu> danhSachPhong = new ArrayList<>();
    private ArrayList<SuatChieu> danhSachSuat = new ArrayList<>();   // các khung giờ
    private ArrayList<LichChieu> danhSachLich = new ArrayList<>();   // suất + phim + phòng + ngày
    private ArrayList<Ve> danhSachVe = new ArrayList<>();

    private int demSuat = 1;   // sinh mã suất: S01, S02, ...
    private int demLich = 1;   // sinh mã lịch: L001, L002, ...
    private int demVe = 1;     // sinh mã vé: V0001, V0002, ...

    //  PHIM 

    public ArrayList<Phim> getDanhSachPhim() {
        return new ArrayList<>(danhSachPhim);
    }

    public Phim timPhim(String maPhim) {
        for (Phim p : danhSachPhim) {
            if (p.getMaPhim().equals(maPhim)) {
                return p;
            }
        }
        return null;
    }

    public void themPhim(String maPhim, String tenPhim, String theLoai, int thoiLuong) {
        kiemTraPhim(maPhim, tenPhim, thoiLuong);
        if (timPhim(maPhim) != null) {
            throw new IllegalArgumentException("Mã phim đã tồn tại.");
        }
        danhSachPhim.add(new Phim(maPhim, tenPhim, theLoai, thoiLuong));
    }

    public void suaPhim(String maPhim, String tenPhim, String theLoai, int thoiLuong) {
        Phim p = timPhim(maPhim);
        if (p == null) {
            throw new IllegalArgumentException("Không tìm thấy phim.");
        }
        kiemTraPhim(maPhim, tenPhim, thoiLuong);
        p.setTenPhim(tenPhim);
        p.setTheLoai(theLoai);
        p.setThoiLuong(thoiLuong);
    }

    public void xoaPhim(String maPhim) {
        Phim p = timPhim(maPhim);
        if (p == null) {
            throw new IllegalArgumentException("Không tìm thấy phim.");
        }
        for (LichChieu l : danhSachLich) {
            if (l.getPhim().getMaPhim().equals(maPhim)) {
                throw new IllegalArgumentException("Phim đang có lịch chiếu, hãy xóa lịch chiếu trước.");
            }
        }
        danhSachPhim.remove(p);
    }

    private void kiemTraPhim(String maPhim, String tenPhim, int thoiLuong) {
        if (maPhim == null || maPhim.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã phim không được để trống.");
        }
        if (tenPhim == null || tenPhim.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên phim không được để trống.");
        }
        if (thoiLuong <= 0) {
            throw new IllegalArgumentException("Thời lượng phải lớn hơn 0.");
        }
    }

    //PHÒNG CHIẾU 

    public ArrayList<PhongChieu> getDanhSachPhong() {
        return new ArrayList<>(danhSachPhong);
    }

    public PhongChieu timPhong(String maPhong) {
        for (PhongChieu pc : danhSachPhong) {
            if (pc.getMaPhong().equals(maPhong)) {
                return pc;
            }
        }
        return null;
    }

    public void themPhong(String maPhong, String tenPhong, int soHang, int soCot) {
        kiemTraPhong(maPhong, tenPhong, soHang, soCot);
        if (timPhong(maPhong) != null) {
            throw new IllegalArgumentException("Mã phòng đã tồn tại.");
        }
        danhSachPhong.add(new PhongChieu(maPhong, tenPhong, soHang, soCot));
    }

    public void suaPhong(String maPhong, String tenPhong, int soHang, int soCot) {
        PhongChieu pc = timPhong(maPhong);
        if (pc == null) {
            throw new IllegalArgumentException("Không tìm thấy phòng.");
        }
        kiemTraPhong(maPhong, tenPhong, soHang, soCot);

        // Phòng đã có lịch chiếu thì không đổi kích thước, vì sơ đồ ghế đã tạo theo kích thước cũ
        boolean doiKichThuoc = soHang != pc.getSoHang() || soCot != pc.getSoCotMoiHang();
        if (doiKichThuoc) {
            for (LichChieu l : danhSachLich) {
                if (l.getPhongChieu().getMaPhong().equals(maPhong)) {
                    throw new IllegalArgumentException("Phòng đã có lịch chiếu, không thể đổi số hàng và số ghế.");
                }
            }
        }
        pc.setTenPhong(tenPhong);
        pc.setSoHang(soHang);
        pc.setSoCotMoiHang(soCot);
    }

    public void xoaPhong(String maPhong) {
        PhongChieu pc = timPhong(maPhong);
        if (pc == null) {
            throw new IllegalArgumentException("Không tìm thấy phòng.");
        }
        for (LichChieu l : danhSachLich) {
            if (l.getPhongChieu().getMaPhong().equals(maPhong)) {
                throw new IllegalArgumentException("Phòng đang có lịch chiếu, hãy xóa lịch chiếu trước.");
            }
        }
        danhSachPhong.remove(pc);
    }

    private void kiemTraPhong(String maPhong, String tenPhong, int soHang, int soCot) {
        if (maPhong == null || maPhong.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã phòng không được để trống.");
        }
        if (tenPhong == null || tenPhong.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên phòng không được để trống.");
        }
        if (soHang < 1 || soHang > 20) {
            throw new IllegalArgumentException("Số hàng phải từ 1 đến 20.");
        }
        if (soCot < 1 || soCot > 30) {
            throw new IllegalArgumentException("Số ghế mỗi hàng phải từ 1 đến 30.");
        }
    }

    // SUẤT CHIẾU (khung giờ) 

    // Sắp theo giờ bắt đầu
    public ArrayList<SuatChieu> getDanhSachSuat() {
        ArrayList<SuatChieu> ds = new ArrayList<>(danhSachSuat);
        ds.sort((a, b) -> a.getGioBatDau().compareTo(b.getGioBatDau()));
        return ds;
    }

    public SuatChieu timSuat(String maSuat) {
        for (SuatChieu s : danhSachSuat) {
            if (s.getMaSuat().equals(maSuat)) {
                return s;
            }
        }
        return null;
    }

    public SuatChieu themSuat(String tenSuat, LocalTime gioBatDau) {
        kiemTraSuat(tenSuat, gioBatDau);
        for (SuatChieu s : danhSachSuat) {
            if (s.getGioBatDau().equals(gioBatDau)) {
                throw new IllegalArgumentException("Đã có suất bắt đầu vào giờ này.");
            }
        }
        SuatChieu suat = new SuatChieu(String.format("S%02d", demSuat++), tenSuat.trim(), gioBatDau);
        danhSachSuat.add(suat);
        return suat;
    }

    public void suaSuat(String maSuat, String tenSuat, LocalTime gioBatDau) {
        SuatChieu suat = timSuat(maSuat);
        if (suat == null) {
            throw new IllegalArgumentException("Không tìm thấy suất chiếu.");
        }
        kiemTraSuat(tenSuat, gioBatDau);

        if (!gioBatDau.equals(suat.getGioBatDau())) {
            if (suatDangDuocDung(maSuat)) {
                throw new IllegalArgumentException("Suất đã có trong lịch chiếu, không thể đổi giờ bắt đầu.");
            }
            for (SuatChieu khac : danhSachSuat) {
                if (khac != suat && khac.getGioBatDau().equals(gioBatDau)) {
                    throw new IllegalArgumentException("Đã có suất bắt đầu vào giờ này.");
                }
            }
        }
        suat.setTenSuat(tenSuat.trim());
        suat.setGioBatDau(gioBatDau);
    }

    public void xoaSuat(String maSuat) {
        SuatChieu suat = timSuat(maSuat);
        if (suat == null) {
            throw new IllegalArgumentException("Không tìm thấy suất chiếu.");
        }
        if (suatDangDuocDung(maSuat)) {
            throw new IllegalArgumentException("Suất đang có trong lịch chiếu, hãy xóa lịch chiếu trước.");
        }
        danhSachSuat.remove(suat);
    }

    private boolean suatDangDuocDung(String maSuat) {
        for (LichChieu l : danhSachLich) {
            if (l.getSuat().getMaSuat().equals(maSuat)) {
                return true;
            }
        }
        return false;
    }

    private void kiemTraSuat(String tenSuat, LocalTime gioBatDau) {
        if (tenSuat == null || tenSuat.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên suất không được để trống.");
        }
        if (gioBatDau == null) {
            throw new IllegalArgumentException("Hãy nhập giờ bắt đầu.");
        }
    }

    //  LỊCH CHIẾU (suất + phim + phòng + ngày)

    // Sắp theo giờ bắt đầu thật (ngày + giờ)
    public ArrayList<LichChieu> getDanhSachLich() {
        ArrayList<LichChieu> ds = new ArrayList<>(danhSachLich);
        ds.sort((a, b) -> a.getGioBatDau().compareTo(b.getGioBatDau()));
        return ds;
    }

    public LichChieu timLich(String maLich) {
        for (LichChieu l : danhSachLich) {
            if (l.getMaLich().equals(maLich)) {
                return l;
            }
        }
        return null;
    }

    public LichChieu themLich(String maSuat, String maPhim, String maPhong,
                              LocalDate ngayChieu, int giaVe) {
        SuatChieu suat = timSuat(maSuat);
        Phim phim = timPhim(maPhim);
        PhongChieu phong = timPhong(maPhong);
        if (suat == null) {
            throw new IllegalArgumentException("Hãy chọn suất chiếu.");
        }
        if (phim == null) {
            throw new IllegalArgumentException("Hãy chọn phim.");
        }
        if (phong == null) {
            throw new IllegalArgumentException("Hãy chọn phòng chiếu.");
        }
        if (ngayChieu == null) {
            throw new IllegalArgumentException("Hãy nhập ngày chiếu.");
        }
        if (giaVe <= 0) {
            throw new IllegalArgumentException("Giá vé phải lớn hơn 0.");
        }

        // Tạo lịch mới (gom đủ suất, phim, phòng) rồi kiểm tra trùng giờ trong cùng phòng
        LichChieu lichMoi = new LichChieu(String.format("L%03d", demLich), ngayChieu,
                suat, phim, phong, giaVe);
        for (LichChieu l : danhSachLich) {
            if (lichMoi.trungGioVoi(l)) {
                throw new IllegalArgumentException("Trùng giờ với lịch chiếu khác trong cùng phòng.");
            }
        }
        demLich++;               // chỉ tăng biến đếm khi lịch hợp lệ
        danhSachLich.add(lichMoi);
        return lichMoi;
    }

    public void xoaLich(String maLich) {
        LichChieu lich = timLich(maLich);
        if (lich == null) {
            throw new IllegalArgumentException("Không tìm thấy lịch chiếu.");
        }
        for (Ve v : danhSachVe) {
            if (v.getLichChieu().getMaLich().equals(maLich) && !v.isDaHuy()) {
                throw new IllegalArgumentException("Lịch chiếu đã có vé bán ra, hãy hủy vé trước.");
            }
        }
        danhSachLich.remove(lich);
    }

    // Một phim được chiếu ở những lịch nào
    public ArrayList<LichChieu> timLichTheoPhim(String maPhim) {
        ArrayList<LichChieu> ketQua = new ArrayList<>();
        for (LichChieu l : danhSachLich) {
            if (l.getPhim().getMaPhim().equals(maPhim)) {
                ketQua.add(l);
            }
        }
        return ketQua;
    }

    // Một phòng có những lịch nào
    public ArrayList<LichChieu> timLichTheoPhong(String maPhong) {
        ArrayList<LichChieu> ketQua = new ArrayList<>();
        for (LichChieu l : danhSachLich) {
            if (l.getPhongChieu().getMaPhong().equals(maPhong)) {
                ketQua.add(l);
            }
        }
        return ketQua;
    }

    // Một suất (khung giờ) được dùng cho những lịch nào
    public ArrayList<LichChieu> timLichTheoSuat(String maSuat) {
        ArrayList<LichChieu> ketQua = new ArrayList<>();
        for (LichChieu l : danhSachLich) {
            if (l.getSuat().getMaSuat().equals(maSuat)) {
                ketQua.add(l);
            }
        }
        return ketQua;
    }

    // VÉ 

    public ArrayList<Ve> getDanhSachVe() {
        return new ArrayList<>(danhSachVe);
    }

    public Ve timVe(String maVe) {
        for (Ve v : danhSachVe) {
            if (v.getMaVe().equals(maVe)) {
                return v;
            }
        }
        return null;
    }

    // Bán vé: viTriGhe là danh sách {hàng, cột}
    public Ve banVe(String maLich, ArrayList<int[]> viTriGhe, String tenKhach, String soDienThoai) {
        LichChieu lich = timLich(maLich);
        if (lich == null) {
            throw new IllegalArgumentException("Hãy chọn lịch chiếu.");
        }
        if (viTriGhe.isEmpty()) {
            throw new IllegalArgumentException("Chưa chọn ghế nào.");
        }
        if (tenKhach == null || tenKhach.trim().isEmpty()) {
            throw new IllegalArgumentException("Hãy nhập tên khách hàng.");
        }

        // kiểm tra TẤT CẢ ghế trước, chưa đánh dấu gì cả
        for (int[] p : viTriGhe) {
            if (p[0] < 0 || p[0] >= lich.getSoHang() || p[1] < 0 || p[1] >= lich.getSoCot()) {
                throw new IllegalArgumentException("Vị trí ghế không hợp lệ.");
            }
            if (lich.daBanGhe(p[0], p[1])) {
                throw new IllegalArgumentException("Ghế " + LichChieu.tenGhe(p[0], p[1]) + " đã được bán.");
            }
        }

        // mọi ghế đều hợp lệ thì mới đánh dấu đã bán
        ArrayList<int[]> viTriLuu = new ArrayList<>();
        for (int[] p : viTriGhe) {
            lich.datGhe(p[0], p[1], true);
            viTriLuu.add(new int[]{p[0], p[1]});
        }

        long tongTien = (long) lich.getGiaVe() * viTriLuu.size();
        String maVe = String.format("V%04d", demVe++);
        Ve ve = new Ve(maVe, lich, viTriLuu, tongTien, tenKhach.trim(),
                soDienThoai == null ? "" : soDienThoai.trim());
        danhSachVe.add(ve);
        return ve;
    }

    // Hủy vé: trả ghế về trống, vé được đánh dấu đã hủy (không xóa khỏi danh sách)
    public void huyVe(String maVe) {
        Ve ve = timVe(maVe);
        if (ve == null) {
            throw new IllegalArgumentException("Không tìm thấy vé.");
        }
        if (ve.isDaHuy()) {
            throw new IllegalArgumentException("Vé này đã được hủy trước đó.");
        }
        LichChieu lich = ve.getLichChieu();
        for (int[] p : ve.getViTriGhe()) {
            lich.datGhe(p[0], p[1], false);
        }
        ve.setDaHuy(true);
    }

    // THỐNG KÊ
    // Vé đã hủy KHÔNG được tính vào doanh thu

    public long tongDoanhThu() {
        long tong = 0;
        for (Ve v : danhSachVe) {
            if (!v.isDaHuy()) {
                tong += v.getTongTien();
            }
        }
        return tong;
    }

    public int tongGheDaBan() {
        int dem = 0;
        for (Ve v : danhSachVe) {
            if (!v.isDaHuy()) {
                dem += v.getViTriGhe().size();
            }
        }
        return dem;
    }

    public int demVeDaHuy() {
        int dem = 0;
        for (Ve v : danhSachVe) {
            if (v.isDaHuy()) {
                dem++;
            }
        }
        return dem;
    }

    // Theo phim: tên phim -> {số ghế đã bán, doanh thu}
    public Map<String, long[]> doanhThuTheoPhim() {
        Map<String, long[]> ketQua = new TreeMap<>();
        for (Ve v : danhSachVe) {
            if (v.isDaHuy()) {
                continue;
            }
            long[] so = ketQua.computeIfAbsent(v.getTenPhim(), k -> new long[2]);
            so[0] += v.getViTriGhe().size();
            so[1] += v.getTongTien();
        }
        return ketQua;
    }

    // Theo ngày bán: ngày -> {số ghế đã bán, doanh thu}
    public Map<LocalDate, long[]> doanhThuTheoNgay() {
        Map<LocalDate, long[]> ketQua = new TreeMap<>();
        for (Ve v : danhSachVe) {
            if (v.isDaHuy()) {
                continue;
            }
            long[] so = ketQua.computeIfAbsent(v.getThoiGianBan().toLocalDate(), k -> new long[2]);
            so[0] += v.getViTriGhe().size();
            so[1] += v.getTongTien();
        }
        return ketQua;
    }

    // LƯU / ĐỌC FILE

    public void luuRaTep(String tenTep) {
        try (ObjectOutputStream ghi = new ObjectOutputStream(new FileOutputStream(tenTep))) {
            ghi.writeObject(this);
        } catch (IOException e) {
            System.out.println("Không ghi được tệp: " + e.getMessage());
        }
    }

    // Chưa có tệp hoặc tệp lỗi thì trả về kho trống
    public static KhoDuLieu docTuTep(String tenTep) {
        File tep = new File(tenTep);
        if (!tep.exists()) {
            return new KhoDuLieu();
        }
        try (ObjectInputStream doc = new ObjectInputStream(new FileInputStream(tep))) {
            return (KhoDuLieu) doc.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Không đọc được tệp: " + e.getMessage());
            return new KhoDuLieu();
        }
    }
}