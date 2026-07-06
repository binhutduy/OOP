package De02;

import java.util.Scanner;

public class QuocGia {
    private String msqg;
    private String tenqg;
    private String tenthudo;
    private double GDP;

    public QuocGia(){
        msqg= new String();
        tenqg= new String();
        tenthudo= new String();
        GDP=0;
    }
    public QuocGia(QuocGia q){
        msqg=new String(q.msqg);
        tenqg=new String(q.tenqg);
        tenthudo= new String(q.tenthudo);
        GDP=q.GDP;
    }
    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ma so quoc gia: ");
        msqg=sc.nextLine();
        System.out.println("Nhap ten quoc gia: ");
        tenqg=sc.nextLine();
        System.out.println("Nhap ten thu do quoc gia: ");
        tenthudo=sc.nextLine();
        do{
            try{
                System.out.println("Nhap GDP quoc gia: ");
                GDP=sc.nextDouble();
            } catch (Exception e) {
                GDP=Double.MAX_VALUE;
                sc.nextLine();
                System.out.println("Khong dung dinh dang, vui long nhap lai!");
            }
        }while(GDP== Double.MAX_VALUE);
    }
    public void in(){
        System.out.println("Ma so quoc gia: "+ msqg +" ,Ten quoc gia: "+ tenqg+
                " ,Ten thu do: "+ tenthudo+" ,GDP: "+ GDP);
    }

    public static void main(String[] args) {
        QuocGia qg1= new QuocGia();
        qg1.nhap();
        qg1.in();

        QuocGia qg2= new QuocGia(qg1);
        qg2.in();
    }
    public double getGDP(){
        return GDP;
    }
    public char getChluc(){
        return ' ';
    }

}
