package De2025;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter n of Students: ");
        int n=sc.nextInt();
        sc.nextLine();
        SinhVien ds[]= new SinhVien[n];
        for(int i=0; i<n; i++){
            System.out.println("Enter student "+(i+1)+" : ");
            ds[i]=new SinhVien();
            ds[i].input();
        }
        System.out.println("\nThe list of Student: ");
        for(SinhVien e: ds){
            e.show();
        }

        int max=0;
        ArrayList<SinhVien> arr= new ArrayList<>();
        for(SinhVien e: ds){
            if(e.getTongtc()> max){
                max=e.getTongtc();
            }
        }
        for(SinhVien e: ds){
            if(e.getTongtc()==max){
                arr.add(e);
            }
        }
        System.out.println("\nThe list of students with the highest credits: ");
        for(SinhVien e: arr){
            e.show2();
            System.out.println();
        }
        double max1=0;
        ArrayList<SinhVien> arr1= new ArrayList<>();
        for(SinhVien e: ds){
            if(e.getTonghp()> max1){
                max1=e.getTonghp();
            }
        }
        for(SinhVien e: ds){
            if(e.getTonghp()==max1){
                arr1.add(e);
            }
        }
        System.out.println("\nThe list of students with the highest tuition fees: ");
        for(SinhVien e: arr1){
            e.show3();
            System.out.println();
        }

    }
}
