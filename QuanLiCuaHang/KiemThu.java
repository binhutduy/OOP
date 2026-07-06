package DeCTUT;
import java.time.LocalDate;
public class KiemThu {
    public static void main() {
        QuanLyCuaHang ql = new QuanLyCuaHang();

// Thêm sản phẩm
        ql.CapNhatSoLuongTon(1, 10); // Không tồn tại → bỏ qua

        SanPham sp1 = new SanPham(1, "Bàn phím cơ RK", 850000, 10, "Royal Kludge");
        var sp2 = new SanPham(2, "Chuột G Pro", 1200000, 8, "Logitech");
        var sp3 = new SanPham(3, "Tai nghe WH-1000", 6500000, 3, "Sony");

        ql.ThemSanPham(sp1);
        ql.ThemSanPham(sp2);
        ql.ThemSanPham(sp3);

// Thêm khách
        var kh1 = new KhachHang("KH001", "Nguyễn Văn Út Mới", "Hà Nội", "VIP");
        var kh2 = new KhachHang("KH002", "Trần Thị Thanh", "Đà Nẵng", "Thuong");
        var kh3 = new KhachHang("KH003", "Lê Văn Tường", "TP.HCM", "Moi");

        ql.ThemKhachHang(kh1);
        ql.ThemKhachHang(kh2);
        ql.ThemKhachHang(kh3);

// Tạo hóa đơn
        var hd1 = new HoaDon(1001, "KH001", java.time.LocalDateTime.of(2025, 11, 10,0,0));
        hd1.getChiTiet().add(new ChiTietHoaDon(1, 2, 950000));   // OK
        hd1.getChiTiet().add(new ChiTietHoaDon(2, 1, 1350000));  // OK

        var hd2 = new HoaDon(1002, "KH002", java.time.LocalDateTime.of(2025, 11, 12,0,0));
        hd2.getChiTiet().add(new ChiTietHoaDon(3, 1, 7200000));  // OK

        var hd3 = new HoaDon(1003, "KH003", java.time.LocalDateTime.of(2025, 11, 15,0,0));
        hd3.getChiTiet().add(new ChiTietHoaDon(1, 15, 900000));  // Lỗi: vượt tồn kho

// Thêm hóa đơn
        ql.ThemHoaDon(hd1);
        ql.ThemHoaDon(hd2);
        ql.ThemHoaDon(hd3); // Bị từ chối

// Thống kê
        var khTop = ql.ThongKeKhachHangMuaNhieuNhat(11, 2025);

        if (khTop != null)
            System.out.println("Khách mua nhiều nhất: " + khTop.getHoTen());
        else
            System.out.println("Không có khách mua hàng vào thời gian này!");

    }
}
