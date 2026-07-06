    package DeThi022022;

    import java.util.Scanner;

    public class DCo {
        private String ten;
        private double dtich;
        private String ngay;

        public DCo(){
            ten=new String();
            dtich=0;
            ngay=new String();
        }

        public DCo(DCo a){
            this.ten = a.ten;
            this.ngay = a.ngay;
            this.dtich = a.dtich;
        }
        public boolean kiemtrangay(String day){
            String[] parts= day.split("-");
            if(parts.length!=3) return false;
            int d=Integer.parseInt(parts[0]);
            int m=Integer.parseInt(parts[1]);
            int y=Integer.parseInt(parts[2]);
            if(y<1) return false;
            if(m<1 || m>12) return false;
            if(m==1|| m==3|| m==5|| m==7|| m==8|| m==10 || m==12){
                if(d < 1 || d > 31) return false;
            }
            else if(m==4|| m==6|| m==9|| m==11){
                if(d < 1 || d > 30) return false;
            }else {
                if((y % 400)==0 || (y%4==0 && y%100!=0)){
                    if(d<1 || d>29) return false;
                }else if(d<1 || d>28) return false;
            }
            return true;
        }
        public  void nhap(){
            Scanner sc= new Scanner(System.in);
            System.out.println("Nhap ten dong co: ");
            ten=sc.nextLine();

            do{
                try{
                    System.out.println("Nhap dung tich dong co: ");
                    dtich=sc.nextDouble();
                }catch (Exception e){
                    dtich=-1;
                    System.out.println("Loi, nhap lai dung tich phai la so va >0!");
                    sc.nextLine();
                }
            }while(dtich <0);
            sc.nextLine();
            System.out.println("Nhap ngay thang nam san xuat(dd-mm-yyyy): ");
            ngay=sc.nextLine();
            while (!kiemtrangay(ngay)){
                System.out.println("Loi, vui long nhap lai, ngay da nhap khong hop le!");
                ngay=sc.nextLine();
            }
        }
        public void in(){
            System.out.println("Dong Co{" +
                    "Ten dong co='" + ten + '\'' +
                    ", dung tich=" + dtich +
                    ", ngay thang nam san xuat='" + ngay + '\'' +
                    '}');
        }
        public String getMonth(){
            return ngay.split("-")[1];
        }
        public String getYear(){
            return ngay.split("-")[2];
        }
        public String toString() {
            return "Dong Co{" +
                    "Ten dong co='" + ten + '\'' +
                    ", dung tich=" + dtich +
                    ", ngay thang nam san xuat='" + ngay + '\'' +
                    '}';
        }

        public static void main(String[] args) {
            DCo d1= new DCo();
            System.out.println("Nhap thong tin dong co 1: ");
            d1.nhap();
            System.out.println("Thong tin dong co 1: ");
            d1.in();

            DCo d2= new DCo(d1);
            System.out.println("Thong tin dong co 2: ");
            d2.in();
        }
    }
