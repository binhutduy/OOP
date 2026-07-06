package De2025;

import java.util.Scanner;

public class SinhVien {
    private String masv;
    private String hoten;
    private String namsinh;
    private MonHoc[] monhocs;
    private int tongtc;
    private double tonghp;
    public SinhVien(){
        masv="";
        hoten="";
        namsinh="";
        monhocs=new MonHoc[0];
        tongtc=0;
        tonghp=0;
    }
    public SinhVien(SinhVien a){
        masv=a.masv;
        hoten=a.hoten;
        namsinh=a.namsinh;
        monhocs = new MonHoc[a.monhocs.length];
        for(int i = 0; i < a.monhocs.length; i++){
            monhocs[i] = new MonHoc(a.monhocs[i]);
        }
        tongtc=a.tongtc;
        tonghp=a.tonghp;
    }
    public void input(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter code of student: ");
        masv=sc.nextLine();
        System.out.println("Enter fullname of student: ");
        hoten=sc.nextLine();
        System.out.println("Enter year of birth of student: ");
        namsinh=sc.nextLine();
        System.out.println("Enter n of subjects: ");
        int n=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the list of subjects: ");
        monhocs= new MonHoc[n];
        tongtc=0;
        tonghp=0;
        for (int i = 0; i < n; i++) {
            monhocs[i]= new MonHoc();
            monhocs[i].input();
            tongtc+=monhocs[i].getSotc();
            tonghp+=monhocs[i].getHocphi();
        }
    }
    public void show(){
        System.out.print("Code of student: "+ masv );
        System.out.print(", Fullname of student: "+ hoten);
        System.out.print(", Sum of credits: "+ tongtc);
        System.out.println(", Sum of tuition fees: "+ tonghp);
    }
    public void show2(){
        System.out.print("Code of student: "+ masv );
        System.out.print(", Fullname of student: "+ hoten);
        System.out.print(", Sum of credits: "+ tongtc);
    }
    public void show3(){
        System.out.print("Code of student: "+ masv );
        System.out.print(", Fullname of student: "+ hoten);
        System.out.println(", Sum of tuition fees: "+ tonghp);
    }
    public int getTongtc(){
        return tongtc;
    }
    public double getTonghp(){
        return tonghp;
    }
}
