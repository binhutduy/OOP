package DeCTUT;

import java.util.Enumeration;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;


public class QuanLyCuaHang {
    private List<SanPham> danhSachSP;
    private List<KhachHang> danhSachKH;
    private List<HoaDon> danhSachHD;
    private Map<String, Double> chietKhauTheoLoai;

    public QuanLyCuaHang(){
        danhSachSP=new ArrayList<>();
        danhSachKH= new ArrayList<>();
        danhSachHD= new ArrayList<>();
        chietKhauTheoLoai= new HashMap<>();
        chietKhauTheoLoai.put("VIP", 0.10);
        chietKhauTheoLoai.put("Thuong", 0.05);
        chietKhauTheoLoai.put("Moi", 0.0);
    }
    public void CapNhatSoLuongTon(int maSP, int soLuongNhapThem){
        for(SanPham e: danhSachSP){
            if(e.getMaSP()==maSP){
                e.setSoLuongTon(e.getSoLuongTon()+soLuongNhapThem);
            }
        }
    }
    public List<SanPham> TimKiemSanPhamTheoNhaCungCap(String nhaCungCap){
        List<SanPham> sp= new ArrayList<>();
        for(SanPham e: danhSachSP){
            if(e.getNhaCungCap().equalsIgnoreCase(nhaCungCap)){
                sp.add(e);
            }
        }
        if(!sp.isEmpty()) return sp;
        return sp;
    }
    public boolean ThemHoaDon(HoaDon hd){
        if(hd== null) return false;
        KhachHang kh=null;
        for(KhachHang e: danhSachKH){
            if(e.getMaKH().equals(hd.getMaKH())){
                kh=e;
                break;
            }
        }
        if(kh == null) return false;
        List<ChiTietHoaDon> dsCT= hd.getChiTiet();
        if(dsCT.isEmpty() || dsCT== null) return false;
        for(ChiTietHoaDon e: dsCT){
            SanPham sp=null;
            for(SanPham t: danhSachSP){
                if(t.getMaSP()==e.getMaSP()){
                    sp=t;
                    break;
                }
            }
            if(sp == null) return false;
            if(e.getSoLuongBan() <=  0 || e.getSoLuongBan() > sp.getSoLuongTon()) return false;
            if(e.getDonGiaBan() <sp.getGiaNhap()*1.1) return false;
        }
        for (ChiTietHoaDon ct : dsCT) {
            for (SanPham sp : danhSachSP) {
                if (sp.getMaSP() == ct.getMaSP()) {
                    sp.setSoLuongTon(sp.getSoLuongTon() - ct.getSoLuongBan());
                    break;
                }
            }
        }
        danhSachHD.add(hd);

        return true;
    }

    public KhachHang ThongKeKhachHangMuaNhieuNhat(int thang, int nam) {
        if (danhSachHD == null || danhSachHD.isEmpty()) return null;

        Map<String, Double> tongTienTheoKH = new HashMap<>();

        for (HoaDon hd : danhSachHD) {
            if (hd.getNgayLap().getMonthValue() != thang ||
                    hd.getNgayLap().getYear() != nam) continue;
            double tongTien = 0;
            for (ChiTietHoaDon ct : hd.getChiTiet()) {
                tongTien += ct.getDonGiaBan() * ct.getSoLuongBan();
            }
            KhachHang kh = null;
            for (KhachHang k : danhSachKH) {
                if (k.getMaKH().equals(hd.getMaKH())) {
                    kh = k;
                    break;
                }
            }
            if (kh == null) continue;
            double chietKhau = 0;
            if (chietKhauTheoLoai.containsKey(kh.getLoaiKH())) {
                chietKhau = chietKhauTheoLoai.get(kh.getLoaiKH());
            }

            double tienThucTe = tongTien * (1 - chietKhau);

            tongTienTheoKH.put(
                    kh.getMaKH(),
                    tongTienTheoKH.getOrDefault(kh.getMaKH(), 0.0) + tienThucTe
            );
        }

        if (tongTienTheoKH.isEmpty()) return null;
        KhachHang kq = null;
        double max = -1;

        for (KhachHang kh : danhSachKH) {
            double tong = tongTienTheoKH.getOrDefault(kh.getMaKH(), 0.0);
            if (tong > max) {
                max = tong;
                kq = kh;
            }
        }

        return kq;
    }
    public void ThemSanPham(SanPham sp){
        if (sp != null) {
            danhSachSP.add(sp);
        }
    }

    public void ThemKhachHang(KhachHang kh){
        if (kh != null) {
            danhSachKH.add(kh);
        }
    }
}
