package De04;

import java.util.Scanner;

public class TPham extends HHoa{
    private String ngaysx;
    private String hansd;
    private char dd;

    public void nhap() {
        super.nhap();
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ngay san xuat cua thuc pham: ");
        ngaysx=sc.nextLine();
        System.out.println("Nhap han su dung cua thuc pham: ");
        hansd=sc.nextLine();
        System.out.println("Nhap ham luong dinh duong cua thuc pham(A, B, C, D, E): ");
        dd=sc.nextLine().charAt(0);
    }
    public char getdd(){
        return dd;
    }
    public void in() {
        super.in();
        System.out.print("Ngay san xuat cua thuc pham: "+ ngaysx);
        System.out.print(", Han su dung cua thuc pham: "+hansd);
        System.out.println(", Ham luong dinh duong cua thuc pham: "+ dd);
    }
    public int getNgayhansd(){
        String[] t=hansd.split("-");
        return Integer.parseInt(t[0]);
    }
    public int getThanghansd(){
        String[] t=hansd.split("-");
        return Integer.parseInt(t[1]);
    }
    public int getNamhansd(){
        String[] t=hansd.split("-");
        return Integer.parseInt(t[2]);
    }
    public static void main(String[] args) {
        HHoa ds[];
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap so luong hang hoa hoac thuc pham: ");
        int n=sc.nextInt();
        ds= new HHoa[n];
        for(int i=0; i<n; i++){
            int c;
            System.out.println("Nhap Hang Hoa(0) hoac Thuc Pham(1): ");
            c= sc.nextInt();
            sc.nextLine();
            if(c==0){
                ds[i]=new HHoa();
            }else ds[i]= new TPham();
            ds[i].nhap();
        }
        System.out.println("Danh sach hang hoa va thuc pham <1000000 va dinh duong A hoac B: ");
        for(HHoa e: ds){
            if(e.getDgia()<1000000 && (e.getdd()=='A' || e.getdd()=='B')) {
                e.in();
            }
        }
        for(int i=0; i<n; i++){
            int d=ds[i].getNgayhansd();
            int m=ds[i].getThanghansd();
            int y=ds[i].getNamhansd();
            if(y<2021 || (y==2021 && m <11) || (y==2021 && m == 11 && d<21)){
                for(int j=i; j<n-1; j++){
                    ds[j]=ds[j+1];
                }
                n--;
                i--;
            }
        }
        System.out.println("Danh sach hang hoa va thuc pham khi da xoa nhung do het han: ");
        for(int i=0; i<n; i++){
            ds[i].in();
        }
    }
}
