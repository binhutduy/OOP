package De02;

import java.util.Scanner;

public class QuocGiaPT extends QuocGia {
    private float ttho;
    private char chluc;
    private double dtich;

    public void nhap(){
        super.nhap();
        Scanner sc= new Scanner(System.in);
        do{
            try{
                System.out.println("Nhap tuoi tho quoc gia: ");
                ttho=sc.nextFloat();
            } catch (Exception e) {
                ttho=Float.MAX_VALUE;
                sc.nextLine();
                System.out.println("Khong dung dinh dang, vui long nhap lai!");
            }
        }while(ttho== Float.MAX_VALUE);
        sc.nextLine();
        System.out.println("Nhap chau luc A: Asia, W: Euro, M: American, U: Australia, P: Africa: ");
        chluc=sc.nextLine().charAt(0);
        do{
            try{
                System.out.println("Nhap dien tich quoc gia: ");
                dtich=sc.nextDouble();
            } catch (Exception e) {
                dtich=Double.MAX_VALUE;
                sc.nextLine();
                System.out.println("Khong dung dinh dang, vui long nhap lai!");
            }
        }while(dtich== Double.MAX_VALUE);

    }
    public void in(){
        super.in();
        System.out.println("Tuoi tho quoc gia: "+ ttho+" ,Chau luc: "+chluc+", Dien tich: "+ dtich);
    }
    public double getGDP(){
        return super.getGDP();
    }
    public char getChluc(){
        return chluc;
    }
    public static void main(String[] args) {
        QuocGia ds[];
        int n;
        Scanner sc=new Scanner(System.in);
        do{
            try{
                System.out.println("Nhap so luong quoc gia");
                n=sc.nextInt();
            } catch (Exception e) {
                n=Integer.MAX_VALUE;
                sc.nextLine();
                System.out.println("Khong dung dinh dang, vui long nhap lai!");
            }
        }while(n== Integer.MAX_VALUE);
        ds= new QuocGia[n];

        for(int i=0; i<n; i++){
            int c;
            System.out.println("Nhap quoc gia (QuocGia: 0, QuocGiaPT: 1): ");
            System.out.println("Nhap lua chon(0 hoac 1): ");
            c=sc.nextInt();
            if(c==0){
                ds[i]= new QuocGia();
            }else {
                ds[i]= new QuocGiaPT();
            }
            sc.nextLine();
            ds[i].nhap();
        }
        System.out.println("Danh sach quoc gia GDP tren 500 den tu Chau Phi; ");
        for(QuocGia q: ds){
            if(q.getGDP() > 500 && q.getChluc()=='P'){
                q.in();
            }
        }
        System.out.println("GDP trung binh cua cac quoc gia phat trien theo moi chau luc: ");
        double sumA=0, sumW=0, sumM=0, sumU=0, sumP=0;
        int cntA=0, cntW=0, cntM=0, cntU=0, cntP=0;

        for(QuocGia e : ds){
            if(e instanceof QuocGiaPT){
                char c = e.getChluc();

                if(c=='A'){
                    sumA += e.getGDP();
                    cntA++;
                }
                else if(c=='W'){
                    sumW += e.getGDP();
                    cntW++;
                }
                else if(c=='M'){
                    sumM += e.getGDP();
                    cntM++;
                }
                else if(c=='U'){
                    sumU += e.getGDP();
                    cntU++;
                }
                else if(c=='P'){
                    sumP += e.getGDP();
                    cntP++;
                }
            }
        }

        System.out.println("+ Chau A: " + (cntA!=0 ? sumA/cntA : 0));
        System.out.println("+ Chau Au: " + (cntW!=0 ? sumW/cntW : 0));
        System.out.println("+ Chau My: " + (cntM!=0 ? sumM/cntM : 0));
        System.out.println("+ Chau Uc: " + (cntU!=0 ? sumU/cntU : 0));
        System.out.println("+ Chau Phi: " + (cntP!=0 ? sumP/cntP : 0));
    }

}
