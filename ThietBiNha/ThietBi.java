package Detheomau1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class ThietBi {
    private String matb, tentb, loaicb;
    private double congsuat, thoigian;


    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ma thiet bi: ");
        matb=sc.nextLine();
        System.out.println("Nhap ten thiet bi: ");
        tentb=sc.nextLine();
        System.out.println("Nhap loai cam bien thiet bi: ");
        loaicb=sc.nextLine();
        System.out.println("Nhap cong suat thiet bi: ");
        congsuat=sc.nextDouble();
        System.out.println("Nhap thoi gian hoat dong thiet bi: ");
        thoigian=sc.nextDouble();
        sc.nextLine();
    }
    public void in(){
        System.out.println("ThietBi{" +
                "matb=" + matb +
                ", tentb=" + tentb +
                ", loaicb=" + loaicb +
                ", congsuat=" + congsuat+
                ", thoigian=" + thoigian  +
                "}");
    }

    public String toString() {
        return "ThietBi{" +
                "matb='" + matb + '\'' +
                ", tentb='" + tentb + '\'' +
                ", loaicb='" + loaicb + '\'' +
                ", congsuat=" + congsuat +
                ", thoigian=" + thoigian +
                '}';
    }
    public double tinhDienNang(){
        return congsuat*thoigian;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap so luong thiet bi: ");
        int n=sc.nextInt();
        sc.nextLine();
        ThietBi tb[]= new ThietBi[n];
        for(int i=0; i<n; i++){
            System.out.println("Nhap thiet bi  thu "+(i+1)+" : ");
            tb[i]= new ThietBi();
            tb[i].nhap();
        }
        System.out.println("cac thiet bi co loai cam bien “Nhiet do” hoac thoi gian hoat dong > 12 gio: ");
        for(ThietBi e: tb){
            if(e.loaicb.equalsIgnoreCase("Nhiet Do") || e.thoigian >12){
                e.in();
            }
        }
        double tongdn=0;
        for(ThietBi e: tb){
            tongdn+=e.tinhDienNang();
        }
        System.out.println("Tong dien nang tieu thu cua tat ca thiet bi: "+ tongdn);
        System.out.println("Thiet bi co cong suat tieu thu lon nhat: ");
        ArrayList<ThietBi> arr= new ArrayList<>();
        double max=0;
        for(ThietBi e: tb){
            if(e.congsuat > max)
                max=e.congsuat;
        }
        for(ThietBi e: tb){
            if(e.congsuat == max)
               arr.add(e);
        }
        for(ThietBi e: arr){
            e.in();
        }
        ArrayList<ThietBi> sapxep= new ArrayList<>();
        for(ThietBi t: tb){
            sapxep.add(t);
        }
        sapxep.sort(Comparator.comparing((ThietBi tb1)-> tb1.thoigian).reversed());
        System.out.println("Danh sach giam dan theo thoi gian hoat dong: ");
        for(ThietBi t: sapxep){
            t.in();
        }
        int nhietdo=0, anhsang=0, chuyendong=0;
        for(ThietBi k: tb){
            if(k.loaicb.equalsIgnoreCase("Nhiet Do")){
                nhietdo++;
            }else if(k.loaicb.equalsIgnoreCase("Anh Sang")){
                anhsang++;
            } else if (k.loaicb.equalsIgnoreCase("Chuyen dong")) {
                chuyendong++;
            }
        }
        System.out.println("So luong thiet bi theo tung loai cam bien: " );
        System.out.println("+ Nhiet Do: "+nhietdo);
        System.out.println("+ Anh Sang: "+anhsang);
        System.out.println("+ Chuyen Dong: "+chuyendong);
    }
}
