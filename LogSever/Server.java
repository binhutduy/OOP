package Detheomau8;

import java.util.Scanner;

public class Server {
    private String ip, tenserver, vitri;

    public Server(){
        ip=tenserver=vitri="";
    }
    public Server(Server a){
        ip=a.ip;
        tenserver=a.tenserver;
        vitri=a.vitri;
    }

    public void nhap(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Nhap ip server: ");
        ip=sc.nextLine();
        System.out.println("Nhap ten server: ");
        tenserver=sc.nextLine();
        System.out.println("Nhap vi tri server: ");
        vitri=sc.nextLine();

    }

    public void in(){
        System.out.println("Server{" +
            "ip='" + ip + '\'' +
                    ", tenserver='" + tenserver + '\'' +
                    ", vitri='" + vitri + '\'' +
                    '}');
    }

    public String toString() {
        return "Server{" +
                "ip='" + ip + '\'' +
                ", tenserver='" + tenserver + '\'' +
                ", vitri='" + vitri + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Server sv1= new Server();
        sv1.nhap();
        System.out.println("Thong tin cua server 1: ");
        sv1.in();
        System.out.println("Thong tin cua server 2: ");
        Server sv2= new Server(sv1);
        sv2.in();
    }
}
