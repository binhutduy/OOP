package Detheomau8;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

public class Log {
    private String idlog, idcilent, thoigian;
    private int maloi;
    private double dungluong;

    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap id log cua sever: ");
        idlog=sc.nextLine();
        System.out.println("Nhap id cilent cua sever: ");
        idcilent=sc.nextLine();
        System.out.println("Nhap thoi gian cua sever: ");
        thoigian=sc.nextLine();
        System.out.println("Nhap ma loi cua sever: ");
        maloi=sc.nextInt();
        System.out.println("Nhap dung luong cua sever: ");
        dungluong= sc.nextDouble();
        sc.nextLine();

    }
    public void in(){
        System.out.println("Log{" +
                "idlog='" + idlog + '\'' +
                ", idcilent='" + idcilent + '\'' +
                ", thoigian='" + thoigian + '\'' +
                ", maloi=" + maloi +
                ", dungluong=" + dungluong +
                '}');
    }
    public String toString() {
        return "Log{" +
                "idlog='" + idlog + '\'' +
                ", idcilent='" + idcilent + '\'' +
                ", thoigian='" + thoigian + '\'' +
                ", maloi=" + maloi +
                ", dungluong=" + dungluong +
                '}';
    }

    public String xacdinhMucDo(){
        if(maloi==500) return "Nang";
        else if(maloi==403 || maloi==404) return "Canh bao";
        return "Binh thuong";
    }
    public int uutien(){
        if(maloi==500) return 1;
        else if(maloi==403 || maloi==404) return 2;
        return 3;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n;
        do{
            try{
                System.out.println("Nhap so luong LOG: ");
                n=sc.nextInt();
            }catch (Exception e){
                n=-1;
                System.out.println("Loi, so luong LOG phai la so va khong <0!");
                sc.nextLine();
            }
        }while(n<0);

        Log l[]= new Log[n];
        sc.nextLine();
        for(int i=0; i< n; i++){
            System.out.println("Nhap log thu "+(i+1)+" : ");
            l[i]= new Log();
            l[i].nhap();
        }
        System.out.println("Danh sach cac log: ");
        for(Log e: l){
            e.in();
        }
        System.out.println("Các log có mức độ \"Nặng\" HOẶC có dung lượng phản hồi > 50 MB: ");
        for(Log e: l){
            if(e.xacdinhMucDo().equalsIgnoreCase("Nang")
                ||e.dungluong>50             ){
                e.in();
            }
        }

        System.out.println("Số lượng request theo từng Mã lỗi HTTP xuất hiện trong danh sách: ");
        HashMap<Integer, Integer> map= new HashMap<>();
        for(Log e: l){
            map.put(e.maloi, map.getOrDefault(e.maloi, 0) +1);
        }
        for(Integer e: map.keySet()){
            System.out.println("+ Ma loi "+ e+": "+ map.get(e));
        }
        System.out.println("Nhap dia chi ip cilent can tim: ");
        String ipci=sc.nextLine();
        double tongDL = 0;
        boolean timThay = false;
        for (Log e : l) {
            if (e.idcilent.equalsIgnoreCase(ipci)) {
                tongDL += e.dungluong;
                timThay = true;
            }
        }
        if (timThay) {
            System.out.println("Tổng dung lượng phản hồi cho IP " + ipci + ": " + tongDL + " MB");
        } else {
            System.out.println("Không tìm thấy nhật ký nào cho IP này.");
        }
        ArrayList<Log> arr = new ArrayList<>();
        for(Log e: l){
            arr.add(e);
        }
        System.out.println("danh sách Log sao cho các lỗi \"Nặng\" nằm trên cùng, tiếp theo là \"Cảnh báo\", cuối cùng là \"Bình thường\": ");
        arr.sort(Comparator.comparing(Log::uutien));
        for(Log e: arr){
            e.in();
        }
    }
}
