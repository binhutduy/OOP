package Detheomau5;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class LoHang {
    private String malo, ngaynhap;
    private int soluong, hanssudung;
    private double gianhap;

    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ma lo: ");
        malo=sc.nextLine();
        System.out.println("Nhap ngay nhap(dd/mm/yyyy: ");
        ngaynhap=sc.nextLine();
        do{
            try{
                System.out.println("Nhap so luong hang: ");
                soluong=sc.nextInt();
            }catch (Exception e){
                soluong=-1;
                System.out.println("Loi, so luong hang phai la so va khong <0!");
                sc.nextLine();
            }
        }while(soluong<0);
        do{
            try{
                System.out.println("Nhap gia nhap hang: ");
                gianhap=sc.nextDouble();
            }catch (Exception e){
                gianhap=-1;
                System.out.println("Loi, gia nhap hang phai la so va khong <0!");
                sc.nextLine();
            }
        }while(gianhap<0);
        do{
            try{
                System.out.println("Nhap han su dung hang: ");
                hanssudung=sc.nextInt();
            }catch (Exception e){
                hanssudung=-1;
                System.out.println("Loi, han su dung hang phai la so va khong <0!");
                sc.nextLine();
            }
        }while(hanssudung<0);
        sc.nextLine();

    }
    public void in(){
        System.out.println("LoHang{" +
                "malo='" + malo + '\'' +
                ", ngaynhap='" + ngaynhap + '\'' +
                ", soluong=" + soluong +
                ", hanssudung=" + hanssudung +
                ", gianhap=" + gianhap +
                '}');
    }
    public String toString() {
        return "LoHang{" +
                "malo='" + malo + '\'' +
                ", ngaynhap='" + ngaynhap + '\'' +
                ", soluong=" + soluong +
                ", hanssudung=" + hanssudung +
                ", gianhap=" + gianhap +
                '}';
    }

    public double tinhTongGiatri(){
        return soluong*gianhap;
    }

    public int getHanssudung() {
        return hanssudung;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        do{
            try{
                System.out.println("Nhap so luong hop dong: ");
                n=sc.nextInt();
            }catch (Exception e){
                n=-1;
                System.out.println("Loi, so luong hop dong phai la so va khong <0!");
                sc.nextLine();
            }
        }while(n<0);

        LoHang lh[]= new LoHang[n];
        sc.nextLine();
        for(int i=0; i< n; i++){
            System.out.println("Nhap lo hang thu "+(i+1)+" : ");
            lh[i]= new LoHang();
            lh[i].nhap();
        }
        System.out.println("Danh sach cac lo hang: ");
        for(LoHang e: lh){
            e.in();
        }
        System.out.println("Nhap gia tri x: ");
        double x=sc.nextDouble();
        System.out.println("Nhap gia tri y: ");
        double y=sc.nextDouble();
        System.out.println("Các lô hàng có Tổng giá trị lô nằm trong khoảng từ X đến Y ");
        for(LoHang e: lh){
            if(e.tinhTongGiatri()>=x && e.tinhTongGiatri() <=y){
                e.in();
            }
        }
        ArrayList<LoHang> arr= new ArrayList<>();
        for(LoHang e: lh){
            arr.add(e);
        }
        arr.sort(Comparator.comparing(LoHang::tinhTongGiatri).reversed());
        int cnt=3;
        System.out.println("lô hàng có Tổng giá trị lớn nhất trong kho: ");
        for(LoHang e: arr){
            e.in();
            cnt--;
            if(cnt==0){
                break;
            }
        }
        System.out.println("danh sách sau khi phân tách: ");
        arr.sort((lh1, lh2) -> {
            boolean isExpiring1 = lh1.getHanssudung() <= 30;
            boolean isExpiring2 = lh2.getHanssudung() <= 30;
            if (isExpiring1 && !isExpiring2) return -1;
            if (!isExpiring1 && isExpiring2) return 1;
            return 0;
        });
        for(LoHang e: arr){
            e.in();
        }
    }
}
