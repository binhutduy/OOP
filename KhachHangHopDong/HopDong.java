package Detheomau4;

import java.util.ArrayList;
import java.util.Scanner;

public class HopDong {
    private String mahd, loaixe;
    private int songay;
    private double dongia;

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ma hop dong: ");
        mahd = sc.nextLine();
        System.out.println("Nhap loai xe hop dong: ");
        loaixe = sc.nextLine();
        do {
            try {
                System.out.println("Nhap so ngay hop dong: ");
                songay = sc.nextInt();
            } catch (Exception e) {
                songay = -1;
                System.out.println("Loi, so ngay phai la so va khong <0!");
                sc.nextLine();
            }
        } while (songay < 0);
        do {
            try {
                System.out.println("Nhap don gia hop dong: ");
                dongia = sc.nextDouble();
            } catch (Exception e) {
                dongia = -1;
                System.out.println("Loi, don gia phai la so va khong <0!");
                sc.nextLine();
            }
        } while (dongia < 0);

        sc.nextLine();
    }

    public void in() {
        System.out.println("HopDong{" +
                "mahd='" + mahd + '\'' +
                ", loaixe='" + loaixe + '\'' +
                ", songay=" + songay +
                ", dongia=" + dongia +
                '}');
    }

    public String toString() {
        return "HopDong{" +
                "mahd='" + mahd + '\'' +
                ", loaixe='" + loaixe + '\'' +
                ", songay=" + songay +
                ", dongia=" + dongia +
                '}';
    }

    public double tinhThanhTien() {
        if (songay >= 5) {
            return songay * dongia * 0.9;
        }
        return songay * dongia;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            try {
                System.out.println("Nhap so luong hop dong: ");
                n = sc.nextInt();
            } catch (Exception e) {
                n = -1;
                System.out.println("Loi, so luong hop dong phai la so va khong <0!");
                sc.nextLine();
            }
        } while (n < 0);

        HopDong hd[] = new HopDong[n];
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap hop dong thu " + (i + 1) + " : ");
            hd[i] = new HopDong();
            hd[i].nhap();
        }
        System.out.println("Danh sach cac hop dong: ");
        for (HopDong e : hd) {
            e.in();
        }
        int cntoto = 0;
        double tongtienthueoto = 0;
        for (HopDong e : hd) {
            if (e.loaixe.equalsIgnoreCase("O to")) {
                cntoto++;
                tongtienthueoto += e.tinhThanhTien();
            }
        }
        System.out.println("Trung binh cong Thanh tien cua rieng" +
                " cac hop dong thue \"O to\": " + (cntoto != 0 ? tongtienthueoto / cntoto : 0));
        ArrayList<HopDong> arr = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        for (HopDong e : hd) {
            if (e.songay < min && e.loaixe.equalsIgnoreCase("Xe may")) min = e.songay;
        }
        for (HopDong e : hd) {
            if (e.songay == min && e.loaixe.equalsIgnoreCase("Xe may")) arr.add(e);
        }
        if (min == Integer.MAX_VALUE) System.out.println("Khong co hop dong xe may nao!");
        else {
            System.out.println("Cac hop dong co So ngay thue it nhat, trong nhom \"Xe may\": ");
            for (HopDong e : arr) {
                e.in();
            }

            int hdduoi3ngay = 0, hd3den7ngay = 0, hdtren7ngay = 0;
            for (HopDong e : hd) {
                if (e.songay < 3) hdduoi3ngay++;
                else if (e.songay <= 7) hd3den7ngay++;
                else hdtren7ngay++;
            }
            System.out.println("so luong hop dong theo nhom thoi gian:");
            System.out.println("+ Duoi 3 ngay: " + hdduoi3ngay);
            System.out.println("+ Tu 3 den 7 ngay: " + hd3den7ngay);
            System.out.println("+ Tren 7 ngay ngay: " + hdtren7ngay);
            System.out.println("Danh sach bo qua cac hop dong co So ngay thue = 0: ");
            for (HopDong e : hd) {
                if (e.songay == 0) continue;
                e.in();
            }
        }
    }
}
