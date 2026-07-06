package De2025;

import java.util.Scanner;

public class MonHoc {
    private String mamon;
    private String tenmon;
    private int sotc;
    private double hocphi;

    public MonHoc(){
        mamon="";
        tenmon="";
        sotc=0;
        hocphi=0;
    }
    public MonHoc(MonHoc a){
        mamon=a.mamon;
        tenmon=a.tenmon;
        sotc=a.sotc;
        hocphi=a.hocphi;
    }

    public void input(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter code of subject: ");
        mamon=sc.nextLine();
        System.out.println("Enter name of subject: ");
        tenmon=sc.nextLine();
        System.out.println("Enter Number of credits: ");
        sotc=sc.nextInt();
        System.out.println("Enter tuition fees of subject: ");
        hocphi=sc.nextDouble();
    }
    public void show(){
        System.out.print("Code of subject: "+ mamon);
        System.out.print(", Name of subject: "+ tenmon);
        System.out.print(", Number of credits: "+ sotc);
        System.out.println(", Tuition fees of subject: "+ hocphi);
    }
    public int getSotc(){
        return sotc;
    }

    public double getHocphi() {
        return hocphi;
    }

}
