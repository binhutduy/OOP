package Detheomau1;

import java.util.Objects;
import java.util.Scanner;

public class NgoiNha {
    private String manha;
    private String tenchu;
    private String diachi;
    private double dientich;

    public NgoiNha() {
        manha= new String();
        tenchu= new String();
        diachi= new String();
        dientich=0;
    }

    public NgoiNha(NgoiNha a) {
        this.dientich = a.dientich;
        this.diachi = a.diachi;
        this.manha = a.manha;
        this.tenchu = a.tenchu;
    }

    public String toString() {
        return "NgoiNha{" +
                "manha='" + manha + '\'' +
                ", tenchu='" + tenchu + '\'' +
                ", diachi='" + diachi + '\'' +
                ", dientich=" + dientich +
                '}';
    }

    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ma nha: ");
        manha=sc.nextLine();
        System.out.println("Nhap ten chu nha: ");
        tenchu=sc.nextLine();
        System.out.println("Nhap dia chi nha: ");
        diachi=sc.nextLine();
        System.out.println("Nhap dien tich nha: ");
        dientich=sc.nextDouble();
    }
    public void in(){
        System.out.println("NgoiNha{" +
                "manha: " + manha +
                ", tenchu: " + tenchu +
                ", diachi: " + diachi +
                ", dientich: " + dientich +
                "}");
    }
    public static void main(String[] args) {
        NgoiNha nha1= new NgoiNha();
        nha1.nhap();
        nha1.in();

        NgoiNha nha2= new NgoiNha(nha1);
        nha2.in();
    }
}
