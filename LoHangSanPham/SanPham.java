package Detheomau5;

import java.util.Scanner;

public class SanPham {
    private String masp, tensp, dvt;
    public SanPham(){
        masp=tensp=dvt="";
    }

    public SanPham(SanPham a) {
        this.masp = a.masp;
        this.tensp = a.tensp;
        this.dvt = a.dvt;
    }
    public void nhap(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Nhap ma san pham: ");
        masp=sc.nextLine();
        System.out.println("Nhap ten san pham: ");
        tensp=sc.nextLine();
        System.out.println("Nhap don vi tinh san pham: ");
        dvt=sc.nextLine();
    }
    public void in(){
        System.out.println("SanPham{" +
                "masp='" + masp + '\'' +
                ", tensp='" + tensp + '\'' +
                ", dvt='" + dvt + '\'' +
                '}');
    }
    public String toString() {
        return "SanPham{" +
                "masp='" + masp + '\'' +
                ", tensp='" + tensp + '\'' +
                ", dvt='" + dvt + '\'' +
                '}';
    }

    public static void main(String[] args) {
        SanPham sp1= new SanPham();
        sp1.nhap();
        sp1.in();

        SanPham sp2= new SanPham(sp1);
        sp2.in();
    }
}
