package DeThi022022;

import java.util.Arrays;
import java.util.Scanner;

public class Xe {
    private String so, ten;
    private long gia;
    private char tthai;
    private DCo[] dc;

    public  void in(){
        System.out.println("Xe{" +
                "Bien so='" + so + '\'' +
                ", Ten chu xe='" + ten + '\'' +
                ", Gia xe=" + gia + (tthai=='C' ? ", Xe duoc luu hanh" : ", Xe KHONG duoc luu hanh")+
                ", Dong co=" + Arrays.toString(dc) +
                '}');
    }
    public String toString() {
        return "Xe{" +
                "Bien so='" + so + '\'' +
                ", Ten chu xe='" + ten + '\'' +
                ", Gia xe=" + gia + (tthai=='C' ? ", Xe duoc luu hanh" : ", Xe KHONG duoc luu hanh")+
                ", Dong co=" + Arrays.toString(dc) +
                '}';
    }
    public double lephi(){
        return gia*0.1;
    }
    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap bien so xe: ");
        so=sc.nextLine();
        System.out.println("Nhap ten chu xe: ");
        ten=sc.nextLine();

        do{
            try{
                System.out.println("Nhap gia tien xe: ");
                gia=sc.nextLong();
            }catch (Exception e){
                gia=-1;
                System.out.println("Loi, nhap lai gia xe phai la so va >0!");
                sc.nextLine();
            }
        }while(gia <0);
        sc.nextLine();

        do{
            try{
                System.out.println("Nhap trang thai luu hanh cua xe(C: co, K: Khong) xe: ");
                tthai=sc.nextLine().charAt(0);
                tthai=Character.toUpperCase(tthai);
            }catch (Exception e){
                tthai=' ';
                System.out.println("Loi, trang thai chi nhap C: co hoac K: khong!");
                sc.nextLine();
            }
        }while(tthai!='C' && tthai!='K');
        int n;
        do{
            try{
                System.out.println("Nhap so luong dong co cua xe: ");
                n=sc.nextInt();
            }catch (Exception e){
                n=-1;
                System.out.println("Loi, so luong dong co phai la so va >0!");
                sc.nextLine();
            }
        }while(n <=0);
        sc.nextLine();
        dc= new DCo[n];
        for(int i=0; i<n ;i++){
            System.out.println("Nhap dong co thu "+(i+1)+": ");
            dc[i]= new DCo();
            dc[i].nhap();
        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        do{
            try{
                System.out.println("Nhap so luong xe: ");
                n=sc.nextInt();
            }catch (Exception e){
                n=-1;
                System.out.println("Loi, so luong xe phai la so va >0!");
                sc.nextLine();
            }
        }while(n <0);
        sc.nextLine();
        Xe[] x= new Xe[n];
        for(int i=0; i<n; i++){
            System.out.println("Nhap xe thu "+(i+1)+" : ");
            x[i]= new Xe();
            x[i].nhap();
        }
        for(int i=0; i<n; i++){
            System.out.println("Thong tin xe thu "+(i+1)+" : ");
            x[i].in();
            System.out.println("Le phi xe thu "+(i+1)+": "+x[i].lephi());
        }
        System.out.println("Cac xe bi thu hoi hoac co gia duoi 10.000.000: ");
        for(Xe e: x){
            if(e.tthai=='K' || e.gia < 10000000){
                e.in();
            }
        }

        double tonglephi=0.0;
        for(Xe e: x){
            for(DCo t: e.dc){
                if(Integer.parseInt(t.getYear())< 2000){
                    tonglephi+=e.lephi();
                    break;
                } else if (Integer.parseInt(t.getYear())==2000 && Integer.parseInt(t.getMonth())<10) {
                    tonglephi+=e.lephi();
                    break;
                }
            }

        }
        System.out.println("Tong le phi truoc ba truoc thang 10 nam 2000: "+tonglephi);
    }
}
