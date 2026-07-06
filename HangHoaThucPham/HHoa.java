package De04;

import java.util.Scanner;

public class HHoa {
    private int mhh;
    private String ten;
    private double dgia;
    private int slg;

    public HHoa(){
        mhh=0;
        ten=new String();
        dgia=0;
        slg=0;
    }
    public HHoa(int mhh, String ten, double dgia, int slg){
        this.mhh=mhh;
        this.ten=new String(ten);
        this.dgia=dgia;
        this.slg=slg;
    }
    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ma so hang hoa: ");
        mhh=sc.nextInt();
        sc.nextLine();
        System.out.println("Nhap ten hang hoa: ");
        ten=sc.nextLine();
        System.out.println("Nhap don gia hang hoa: ");
        dgia=sc.nextDouble();
        System.out.println("Nhap so luong hang hoa: ");
        slg=sc.nextInt();
    }
    public void in(){
        System.out.print("Ma so hang hoa: "+mhh);
        System.out.print(", Ten hang hoa: "+ten);
        System.out.print(", Don gia hang hoa: "+dgia);
        System.out.println(", So luong hang hoa: "+slg);
    }
    public static void main(String[] args) {
        HHoa hh1= new HHoa();
        hh1.nhap();
        hh1.in();
        HHoa hh2= new HHoa(hh1.mhh, hh1.ten, hh1.dgia, hh1.slg);
        hh2.in();

    }
    public double getDgia() {
        return dgia;
    }
    public char getdd(){
        return ' ';
    }
    public int getNgayhansd(){
        return 0;
    }
    public int getThanghansd(){
        return 0;
    }
    public int getNamhansd(){
        return 0;
    }

}
