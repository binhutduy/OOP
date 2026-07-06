package DeCTUT;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

class SanPham {
    private int maSP;
    private String tenSP;
    private double giaNhap;
    private int soLuongTon;
    private String nhaCungCap;

    public SanPham(int maSP, String tenSP, double giaNhap, int soLuongTon, String nhaCungCap) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.giaNhap = giaNhap;
        this.soLuongTon = soLuongTon;
        this.nhaCungCap = nhaCungCap;
    }

    public int getMaSP() { return maSP; }
    public void setMaSP(int maSP) { this.maSP = maSP; }

    public String getTenSP() { return tenSP; }
    public void setTenSP(String tenSP) { this.tenSP = tenSP; }

    public double getGiaNhap() { return giaNhap; }
    public void setGiaNhap(double giaNhap) { this.giaNhap = giaNhap; }

    public int getSoLuongTon() { return soLuongTon; }
    public void setSoLuongTon(int soLuongTon) { this.soLuongTon = soLuongTon; }

    public String getNhaCungCap() { return nhaCungCap; }
    public void setNhaCungCap(String nhaCungCap) { this.nhaCungCap = nhaCungCap; }

    @Override
    public String toString() {
        return String.format("%d - %s - NCC: %s - Tồn: %d", maSP, tenSP, nhaCungCap, soLuongTon);
    }
}

class KhachHang {
    private String maKH;
    private String hoTen;
    private String diaChi;
    private String loaiKH;

    public KhachHang(String maKH, String hoTen, String diaChi, String loaiKH) {
        this.maKH = maKH;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.loaiKH = loaiKH;
    }

    public String getMaKH() { return maKH; }
    public void setMaKH(String maKH) { this.maKH = maKH; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    public String getLoaiKH() { return loaiKH; }
    public void setLoaiKH(String loaiKH) { this.loaiKH = loaiKH; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s) - %s", maKH, hoTen, loaiKH, diaChi);
    }
}

class HoaDon {
    private int soHD;
    private String maKH;
    private LocalDateTime ngayLap;
    private List<ChiTietHoaDon> chiTiet;

    public HoaDon(int soHD, String maKH, LocalDateTime ngayLap) {
        this.soHD = soHD;
        this.maKH = maKH;
        this.ngayLap = ngayLap;
        this.chiTiet = new ArrayList<>();
    }

    public int getSoHD() { return soHD; }
    public void setSoHD(int soHD) { this.soHD = soHD; }

    public String getMaKH() { return maKH; }
    public void setMaKH(String maKH) { this.maKH = maKH; }

    public LocalDateTime getNgayLap() { return ngayLap; }
    public void setNgayLap(LocalDateTime ngayLap) { this.ngayLap = ngayLap; }

    public List<ChiTietHoaDon> getChiTiet() { return chiTiet; }
    public void setChiTiet(List<ChiTietHoaDon> chiTiet) { this.chiTiet = chiTiet; }
}

class ChiTietHoaDon {
    private int maSP;
    private int soLuongBan;
    private double donGiaBan;

    public ChiTietHoaDon(int maSP, int soLuongBan, double donGiaBan) {
        this.maSP = maSP;
        this.soLuongBan = soLuongBan;
        this.donGiaBan = donGiaBan;
    }

    public int getMaSP() { return maSP; }
    public void setMaSP(int maSP) { this.maSP = maSP; }

    public int getSoLuongBan() { return soLuongBan; }
    public void setSoLuongBan(int soLuongBan) { this.soLuongBan = soLuongBan; }

    public double getDonGiaBan() { return donGiaBan; }
    public void setDonGiaBan(double donGiaBan) { this.donGiaBan = donGiaBan; }
}

class Thuoc {
    private int maThuoc;
    private String tenThuoc;
    private double giaNhap;
    private int soLuongTon;
    private String nhaSanXuat;

    public Thuoc(int maThuoc, String tenThuoc, double giaNhap, int soLuongTon, String nhaSanXuat) {
        this.maThuoc = maThuoc;
        this.tenThuoc = tenThuoc;
        this.giaNhap = giaNhap;
        this.soLuongTon = soLuongTon;
        this.nhaSanXuat = nhaSanXuat;
    }

    public int getMaThuoc() { return maThuoc; }
    public void setMaThuoc(int maThuoc) { this.maThuoc = maThuoc; }

    public String getTenThuoc() { return tenThuoc; }
    public void setTenThuoc(String tenThuoc) { this.tenThuoc = tenThuoc; }

    public double getGiaNhap() { return giaNhap; }
    public void setGiaNhap(double giaNhap) { this.giaNhap = giaNhap; }

    public int getSoLuongTon() { return soLuongTon; }
    public void setSoLuongTon(int soLuongTon) { this.soLuongTon = soLuongTon; }

    public String getNhaSanXuat() { return nhaSanXuat; }
    public void setNhaSanXuat(String nhaSanXuat) { this.nhaSanXuat = nhaSanXuat; }

    @Override
    public String toString() {
        return String.format("%d - %s - NSX: %s - Tồn: %d", maThuoc, tenThuoc, nhaSanXuat, soLuongTon);
    }
}

class BenhNhan {
    private String maBN;
    private String hoTen;
    private String diaChi;
    private String loaiBN;

    public BenhNhan(String maBN, String hoTen, String diaChi, String loaiBN) {
        this.maBN = maBN;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.loaiBN = loaiBN;
    }

    public String getMaBN() { return maBN; }
    public void setMaBN(String maBN) { this.maBN = maBN; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    public String getLoaiBN() { return loaiBN; }
    public void setLoaiBN(String loaiBN) { this.loaiBN = loaiBN; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s) - %s", maBN, hoTen, loaiBN, diaChi);
    }
}

class DonThuoc {
    private int soDT;
    private String maBN;
    private LocalDateTime ngayKe;
    private List<ChiTietDonThuoc> chiTiet;

    public DonThuoc(int soDT, String maBN, LocalDateTime ngayKe) {
        this.soDT = soDT;
        this.maBN = maBN;
        this.ngayKe = ngayKe;
        this.chiTiet = new ArrayList<>();
    }

    public int getSoDT() { return soDT; }
    public void setSoDT(int soDT) { this.soDT = soDT; }

    public String getMaBN() { return maBN; }
    public void setMaBN(String maBN) { this.maBN = maBN; }

    public LocalDateTime getNgayKe() { return ngayKe; }
    public void setNgayKe(LocalDateTime ngayKe) { this.ngayKe = ngayKe; }

    public List<ChiTietDonThuoc> getChiTiet() { return chiTiet; }
    public void setChiTiet(List<ChiTietDonThuoc> chiTiet) { this.chiTiet = chiTiet; }
}

class ChiTietDonThuoc {
    private int maThuoc;
    private int soLuong;
    private double donGia;

    public ChiTietDonThuoc(int maThuoc, int soLuong, double donGia) {
        this.maThuoc = maThuoc;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public int getMaThuoc() { return maThuoc; }
    public void setMaThuoc(int maThuoc) { this.maThuoc = maThuoc; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
}

class Sach {
    private int maSach;
    private String tenSach;
    private double giaNhap;
    private int soLuongTon;
    private String nhaXuatBan;

    public Sach(int maSach, String tenSach, double giaNhap, int soLuongTon, String nhaXuatBan) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.giaNhap = giaNhap;
        this.soLuongTon = soLuongTon;
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getMaSach() { return maSach; }
    public void setMaSach(int maSach) { this.maSach = maSach; }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) { this.tenSach = tenSach; }

    public double getGiaNhap() { return giaNhap; }
    public void setGiaNhap(double giaNhap) { this.giaNhap = giaNhap; }

    public int getSoLuongTon() { return soLuongTon; }
    public void setSoLuongTon(int soLuongTon) { this.soLuongTon = soLuongTon; }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    @Override
    public String toString() {
        return String.format("%d - %s - NXB: %s - Tồn: %d", maSach, tenSach, nhaXuatBan, soLuongTon);
    }
}

class DocGia {
    private String maDG;
    private String hoTen;
    private String diaChi;
    private String loaiDG;

    public DocGia(String maDG, String hoTen, String diaChi, String loaiDG) {
        this.maDG = maDG;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.loaiDG = loaiDG;
    }

    public String getMaDG() { return maDG; }
    public void setMaDG(String maDG) { this.maDG = maDG; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    public String getLoaiDG() { return loaiDG; }
    public void setLoaiDG(String loaiDG) { this.loaiDG = loaiDG; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s) - %s", maDG, hoTen, loaiDG, diaChi);
    }
}

class HoaDonMuaSach {
    private int soHD;
    private String maDG;
    private LocalDateTime ngayMua;
    private List<ChiTietHoaDonMuaSach> chiTiet;

    public HoaDonMuaSach(int soHD, String maDG, LocalDateTime ngayMua) {
        this.soHD = soHD;
        this.maDG = maDG;
        this.ngayMua = ngayMua;
        this.chiTiet = new ArrayList<>();
    }

    public int getSoHD() { return soHD; }
    public void setSoHD(int soHD) { this.soHD = soHD; }

    public String getMaDG() { return maDG; }
    public void setMaDG(String maDG) { this.maDG = maDG; }

    public LocalDateTime getNgayMua() { return ngayMua; }
    public void setNgayMua(LocalDateTime ngayMua) { this.ngayMua = ngayMua; }

    public List<ChiTietHoaDonMuaSach> getChiTiet() { return chiTiet; }
    public void setChiTiet(List<ChiTietHoaDonMuaSach> chiTiet) { this.chiTiet = chiTiet; }
}

class ChiTietHoaDonMuaSach {
    private int maSach;
    private int soLuong;
    private double donGia;

    public ChiTietHoaDonMuaSach(int maSach, int soLuong, double donGia) {
        this.maSach = maSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public int getMaSach() { return maSach; }
    public void setMaSach(int maSach) { this.maSach = maSach; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
}
