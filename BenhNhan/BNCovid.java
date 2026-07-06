package De01;

import java.util.Scanner;

public class BNCovid extends BNhan{
    private String ngay;
    private char loai;
    private String odich;
    private String noi;

    public void nhap() {
        super.nhap();
        Scanner sc= new Scanner(System.in);
        System.out.println("Ngay-thang-nam cach ly: ");
        ngay=sc.nextLine();
        System.out.println("Loai nhiem(0: F0, 1:  F1, 2: F2,...): ");
        loai=sc.nextLine().charAt(0);
        System.out.println("O dich: ");
        odich= sc.nextLine();
        System.out.println("Noi cach ly: ");
        noi= sc.nextLine();
    }

    public void in() {
        super.in();
        System.out.print("Ngay-thang-nam cach ly: "+ ngay);
        System.out.print(", Loai nhiem: "+ loai);
        System.out.print(", O dich: "+ odich);
        System.out.println(", Noi cach ly: "+ noi);
    }
    public char getLoai(){
        return loai;
    }
    public String getOdich(){
        return odich;
    }

    public int getNgay(){
        String[] t = ngay.split("-");
        return Integer.parseInt(t[0]);
    }

    public int getThang(){
        String[] t = ngay.split("-");
        return Integer.parseInt(t[1]);
    }

    public int getNam(){
        String[] t = ngay.split("-");
        return Integer.parseInt(t[2]);
    }


    public static void main(String[] args) {
        BNhan ds[];
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap so luong benh nhan: ");
        int n=sc.nextInt();
        ds = new BNhan[n];
        for(int i=0; i< n; i++){
            int choice;
            System.out.println("Nhap benh nhan(BNhan: 0, BNCovid: 1): " );
            choice=sc.nextInt();
            sc.nextLine();
            if(choice==0){
                ds[i]= new BNhan();
            }else ds[i]= new BNCovid();

            ds[i].nhap();
        }
        System.out.println("Danh sach benh nhan Covid-19 loai F1 tai o dich Cong ty Hosiden: ");
        for(BNhan b: ds){
            if(b instanceof BNCovid){
                if(b.getLoai()=='1' && b.getOdich().equalsIgnoreCase("Cong ty Hosiden")){
                    b.in();
                }
            }
        }
        System.out.println();
        System.out.println("Danh sach benh nhan het cach ly: ");
        for(BNhan e : ds){
            if(e instanceof BNCovid){
                int d = e.getNgay();
                int m = e.getThang();
                int y = e.getNam();

                if(
                        (y < 2021) ||
                                (y == 2021 && m < 5) ||
                                (y == 2021 && m == 5 && 18 - d > 14)
                ){
                    e.in();
                }
            }
        }
    }
}
