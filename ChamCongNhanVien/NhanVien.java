package Detheomau3;

import java.util.Scanner;

public class NhanVien {
    private String manv, hoten, phongban, capbac;

    public NhanVien(){
        manv= new String();
        hoten= new String();
        phongban= new String();
        capbac= new String();
    }

    public NhanVien(NhanVien a) {
        this.manv = a.manv;
        this.hoten = a.hoten;
        this.phongban = a.phongban;
        this.capbac = a.capbac;
    }
    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ma nhan vien: ");
        manv=sc.nextLine();
        System.out.println("Nhap ho ten nhan vien: ");
        hoten=sc.nextLine();
        System.out.println("Nhap phong ban nhan vien: ");
        phongban=sc.nextLine();
        System.out.println("Nhap cap bac nhan vien: ");
        capbac=sc.nextLine();

    }
    public String toString() {
        return "NhanVien{" +
                "manv='" + manv + '\'' +
                ", hoten='" + hoten + '\'' +
                ", phongban='" + phongban + '\'' +
                ", capbac='" + capbac + '\'' +
                '}';
    }
    public void in(){
        System.out.println("NhanVien{" +
                "manv=" + manv +
                ", hoten=" + hoten +
                ", phongban=" + phongban +
                ", capbac=" + capbac +
                '}');
    }
    public static void main(String[] args) {
        NhanVien nv1= new NhanVien();
        nv1.nhap();
        nv1.in();

        NhanVien nv2= new NhanVien(nv1);
        nv2.in();
    }
}
