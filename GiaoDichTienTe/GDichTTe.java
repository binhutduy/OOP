package DeThi012020;

import java.util.HashMap;
import java.util.Scanner;

public class GDichTTe extends GDich {
    private double dongia;
    private int soluong;
    private char loai;
    private double tigia;

    public void nhap(){
        super.nhap();
        Scanner sc= new Scanner(System.in);

        do{
            try{
                System.out.println("Nhap don gia: ");
                dongia=sc.nextDouble();
            }catch (Exception e){
                dongia=-1;
                System.out.println("Loi, don gia phai la so va khong <0!");
                sc.nextLine();
            }
        }while(dongia<0);
        do{
            try{
                System.out.println("Nhap so luong: ");
                soluong=sc.nextInt();
            }catch (Exception e){
                soluong=-1;
                System.out.println("Loi, so luong phai la so va khong <0!");
                sc.nextLine();
            }
        }while(soluong<0);

        sc.nextLine();

        do{
            try{
                System.out.println("Nhap loai tien te giao dich(V: tien VN, U: tien USD, E: tien Euro): ");
                loai=sc.nextLine().charAt(0);
                loai = Character.toUpperCase(loai);
            }catch (Exception e){
                loai='K';
                System.out.println("Loi, loai tien phai la(V, E or U)!");
                sc.nextLine();
            }
        }while(loai!='V' && loai !='U' && loai !='E');
        do{
            try{
                System.out.println("Nhap ti gia: ");
                tigia=sc.nextDouble();
            }catch (Exception e){
                tigia=-1;
                System.out.println("Loi, ti gia phai la so va khong <0!");
                sc.nextLine();
            }
        }while(tigia<0);

        sc.nextLine();
    }

    public void in() {
        System.out.println(super.toString() + ", GDichTTe{" +
                "dongia=" + dongia +
                ", soluong=" + soluong +
                ", loai=" + loai +
                ", tigia=" + tigia +
                '}');
    }
    public String toString() {
        return super.toString()+", GDichTTe{" +
                "dongia=" + dongia +
                ", soluong=" + soluong +
                ", loai=" + loai +
                ", tigia=" + tigia +
                '}';
    }
    public void thongkesotien(GDich[] gd){
        HashMap<String, Double> map= new HashMap<>();
        for(GDich e: gd){
            if(e instanceof GDichTTe){
                String monthyear=e.getMonth()+"/"+e.getYear();
                map.put(monthyear, map.getOrDefault(monthyear, 0.0)+e.thanhTien());
            }
        }
        for(String e: map.keySet()){
            System.out.println("Thang/nam: "+ e+", so tien giao dich: "+ map.get(e));
        }
    }
    public double thanhTien(){
        if(loai!='V') return soluong*dongia*tigia;
        return soluong*dongia;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap so luong giao dich va giao dich tien te: ");
        int n=sc.nextInt();
        sc.nextLine();
        GDich gd[]= new GDich[n];
        for(int i=0; i<n; i++){
            int choice;
            System.out.println("Nhap loai giao dich(1. Giao Dich, 2: Giao dich tien te): ");
            choice= sc.nextInt();
            sc.nextLine();
            if(choice==1){
                gd[i]=new GDich();
            }else gd[i]= new GDichTTe();
            System.out.println("Nhap giao dich thu "+(i+1)+" : ");
            gd[i].nhap();
        }
        System.out.println("Danh sach cac giao dich va giao dich tien te");
        for(int i=0; i<n; i++){
            System.out.println("Giao dich thu "+(i+1)+": ");
            gd[i].in();
        }
        System.out.println();
        System.out.println("Cac giao dich tien te co gia tri tren 100000 VND: ");
        for(GDich e: gd){
            if(e instanceof GDichTTe){
                if(((GDichTTe) e).thanhTien() >100000){
                    e.in();
                }
            }
        }
        System.out.println();
        System.out.println("Thong ke so tien giao dich theo thang-nam: ");
        GDichTTe gdt= new GDichTTe();
        gdt.thongkesotien(gd);
    }
}
