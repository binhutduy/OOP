package DeThi012020;

import java.util.Scanner;

public class GDich {
    private int mgd;
    private String hten,ngay;
    private boolean tthai;

    public GDich(){
        mgd=0;
        hten=new String();
        ngay=new String();
        tthai=false;
    }

    public GDich(GDich a) {
        this.mgd = a.mgd;
        this.tthai = a.tthai;
        this.ngay = a.ngay;
        this.hten = a.hten;
    }
    public boolean kiemtrangay(String day){
        String[] parts = day.split("/");
        if(parts.length != 3) return false;
        int d = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        int y = Integer.parseInt(parts[2]);
        if(y < 0) return false;
        if(m<1 || m>12) return false;
        if(m==1 || m==3 || m==5 || m==7 || m==8|| m==10 || m==12){
            if(d<1|| d>31) return false;
        } else if (m==4 || m==6 || m==9 || m==11) {
            if(d<1|| d>30) return false;
        }else{
            if(y % 400==0 || (y%4==0 && y%100!=0 )){
                if(d>29) return false;
            }else if(d > 28) return false;
        }
        return true;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);

        do {
            try {
                System.out.println("Nhap ma giao dich: ");
                mgd = sc.nextInt();
            } catch (Exception e) {
                mgd = Integer.MAX_VALUE;
                System.out.println("Loi, ma giao dich    phai la so!");
                sc.nextLine();
            }
        } while (mgd == Integer.MAX_VALUE);
        sc.nextLine();
        System.out.println("NHap ho ten nguoi giao dich: ");
        hten = sc.nextLine();
        System.out.println("Nhap ngay giao dich(dd/mm/yyyy): ");
        ngay = sc.nextLine();
        while (!kiemtrangay(ngay)) {
            System.out.println("Ngay khong hop le, nhap lai ngay giao dich!");
            ngay = sc.nextLine();
        }

        do {
            try {
                System.out.println("Nhap trang thai giao dich(Thanh cong: true, That bai: false): ");
                tthai = sc.nextBoolean();
                break;
            } catch (Exception e) {
                System.out.println("Loi, trang thai chi nhap true hoac false!");
                sc.nextLine();
            }
        } while (true);
    }
    public void in(){
        System.out.println("GDich{" +
                "mgd=" + mgd +
                ", hten='" + hten + '\'' +
                ", ngay='" + ngay + '\'' + (tthai==true ? ", Giao dich thanh cong" : ", Giao dich that bai")+
                '}');
    }
    public String toString() {
        return "GDich{" +
                "mgd=" + mgd +
                ", hten='" + hten + '\'' +
                ", ngay='" + ngay + '\''
                + (tthai==true ? ", Giao dich thanh cong" : ", Giao dich that bai")+
                '}';
    }
    public String getDay(){
        return ngay.split("/")[0];
    }
    public String getMonth(){
        return ngay.split("/")[1];
    }
    public String getYear(){
        return ngay.split("/")[2];
    }
    public double thanhTien(){
        return 0;
    }
    public static void main(String[] args) {
        GDich gd1= new GDich();
        System.out.println("Nhap thong tin giao dich 1: ");
        gd1.nhap();
        System.out.println("Thong tin giao dich 1: ");
        gd1.in();

        GDich gd2= new GDich(gd1);
        System.out.println("Thong tin giao dich 2: ");
        gd2.in();
    }
}
