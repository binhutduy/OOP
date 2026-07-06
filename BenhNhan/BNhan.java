package De01;

import java.util.Scanner;

public class BNhan {
    private String hoten;
    private boolean gtinh;
    private int nsinh;
    private float cnang;

    public BNhan(){
        hoten= new String();
        gtinh=true;
        nsinh=1;
        cnang=0;
    }
    public BNhan(BNhan b){
        hoten=new String(b.hoten);
        gtinh= b.gtinh;
        nsinh= b.nsinh;
        cnang= b.cnang;
    }
    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ho va ten benh nhan: ");
        hoten= sc.nextLine();
        System.out.println("Nhap gioi tinh benh nhan(Nam: true, Nu: false): ");
        gtinh=sc.nextBoolean();
        System.out.println("Nhap nam sinh benh nhan: ");
        nsinh= sc.nextInt();
        System.out.println("Nhap can nang benh nhan: ");
        cnang= sc.nextFloat();
    }
    public void in(){
        System.out.println("Ho va ten benh nhan: "+ hoten+", Nam sinh: "+nsinh+ " ,Gioi tinh: "+
                    (gtinh ? "Nam" : "Nu")+ ", Can Nang: "+ cnang);
    }
    public static void main(String[] args) {
        BNhan bn1= new BNhan();
        bn1.nhap();
        bn1.in();
        BNhan bn2= new BNhan(bn1);
        bn2.in();
    }
    public char getLoai(){
        return ' ';
    }
    public String getOdich(){
        return "";
    }
    public int getNgay(){
        return 0;
    }

    public int getThang(){
        return 0;
    }

    public int getNam(){
        return 0;
    }
}
