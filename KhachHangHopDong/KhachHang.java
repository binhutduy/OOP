package Detheomau4;

import java.util.Scanner;

public class KhachHang {
    private String makh, tenkh, cccd;

    public KhachHang(){
        makh=new String();
        tenkh=new String();
        cccd=new String();
    }

    public KhachHang(KhachHang a) {
        this.makh = a.makh;
        this.tenkh = a.tenkh;
        this.cccd = a.cccd;
    }

    public  void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ma khach hang: ");
        makh=sc.nextLine();
        System.out.println("Nhap ten khach hang: ");
        tenkh=sc.nextLine();
        System.out.println("Nhap can cuoc cong dan khach hang: ");
        cccd=sc.nextLine();
    }
    public void in(){
        System.out.println("KhachHang{" +
                "makh='" + makh + '\'' +
                ", tenkh='" + tenkh + '\'' +
                ", cccd='" + cccd + '\'' +
                '}');
    }
    public String toString() {
        return "KhachHang{" +
                "makh='" + makh + '\'' +
                ", tenkh='" + tenkh + '\'' +
                ", cccd='" + cccd + '\'' +
                '}';
    }

    public static void main(String[] args) {
        KhachHang kh1= new KhachHang();
        kh1.nhap(); kh1.in();
        KhachHang kh2= new KhachHang(kh1);
        kh2.in();
    }
}
