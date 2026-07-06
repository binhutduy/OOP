package Detheomau3;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class ChamCong {
    private String maca, ngaylam,  loaica;
    private double sogiolam;
    private double tienthuong;
    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ma ca: ");
        maca=sc.nextLine();
        System.out.println("Nhap ngay lam: ");
        ngaylam=sc.nextLine();
        System.out.println("Nhap loai ca: ");
        loaica=sc.nextLine();
        System.out.println("Nhap so gio lam: ");
        sogiolam=sc.nextDouble();
        sc.nextLine();

    }
    public void in(){
        System.out.println("ChamCong{" +
                "maca='" + maca + '\'' +
                ", ngaylam='" + ngaylam + '\'' +
                ", loaica='" + loaica + '\'' +
                ", sogiolam=" + sogiolam +
                '}');
    }
    public void setTienthuong(double tien){
        tienthuong=tien;
    }
    public void inluong(){
        System.out.println("ChamCong{" +
                "maca='" + maca + '\'' +
                ", ngaylam='" + ngaylam + '\'' +
                ", loaica='" + loaica + '\'' +
                ", sogiolam=" + sogiolam +", Tien luong="+tinhLuong()+
                '}');
    }
    public String toString() {
        return "ChamCong{" +
                "maca='" + maca + '\'' +
                ", ngaylam='" + ngaylam + '\'' +
                ", loaica='" + loaica + '\'' +
                ", sogiolam=" + sogiolam +
                '}';
    }
    public double tinhLuong(){
        if(loaica.equalsIgnoreCase("Dem")){
            return sogiolam*50000*1.3+ tienthuong;
        }
        return sogiolam*50000+tienthuong;
    }

    public double getSogiolam() {
        return sogiolam;
    }

    public String getMaca() {
        return maca;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap so luong ca cham cong: ");
        int n=sc.nextInt();
        sc.nextLine();
        ChamCong cn[]= new ChamCong[n];
        for(int i=0; i<n; i++){
            System.out.println("Nhap ca cham cong thu "+(i+1)+" : ");
            cn[i]= new ChamCong();
            cn[i].nhap();
        }
        System.out.println("Danh sach cac ca cham cong: ");
        for(ChamCong e: cn){
            e.in();
        }
        System.out.println("Cac ca lam \"Dem\" co so gio lam duoi 4 tieng: ");
        for(ChamCong e: cn){
            if(e.loaica.equalsIgnoreCase("Dem") && e.sogiolam <4){
                e.in();
            }
        }
        int cnt=0;
        for(ChamCong e: cn){
            if(e.sogiolam <8) cnt++;
        }
        System.out.println("So ca lam viec bi vi pham (So gio lam < 8): "+ cnt);

        for(ChamCong e: cn){
            if(e.sogiolam >=10)
                e.setTienthuong(100000);
        }
        System.out.println("Danh sach cac ca cham cong sau khi thuong: ");
        for(ChamCong e: cn){
            e.inluong();
        }
        ArrayList<ChamCong> arr= new ArrayList<>();
        for(ChamCong e: cn){
            arr.add(e);
        }

        arr.sort(
                Comparator.comparing(ChamCong::getSogiolam, Comparator.reverseOrder())
                        .thenComparing(ChamCong::getMaca)
        );
//        arr.sort(
//                Comparator.comparing((ChamCong c)-> c.getSogiolam(), Comparator.reverseOrder())
//                        .thenComparing((ChamCong c)-> c.getMaca())
//        );
        System.out.println("Danh sach giam dan theo So gio lam. Neu So gio lam bang nhau, sap xep tang dan theo Ma ca: ");
        for(ChamCong a: arr){
            a.in();
        }
    }
}
