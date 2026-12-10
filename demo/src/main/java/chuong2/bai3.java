package chuong2;

import java.util.Scanner;
//Bài 2.
//Xây dựng lớp Employee gồm họ tên và căn cước công dân. Ngoài constructor
//còn có phương thức nhập, xuất họ tên và căn cước công dân.
public class bai3 {
String hoten;
String cccd;
    public bai3(){
    //khong có tham so
    hoten = "trong dat";
    cccd ="012456";
    }
    public bai3(String ht, String cd){
        // co tham so
        hoten = ht;
        cccd = cd;
    }
    public void nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("hay nhap ho ten :");
        hoten = sc.nextLine();
        System.out.println("hay nhap cccd :");
        cccd = sc.nextLine();
    }
    public void xuat(){
        System.out.println("ho ten :"+hoten);
        System.out.println("cccd :"+cccd);
    } 
    public static void main(String[]args){
       // Scanner sc = new Scanner(System.in);
         //bai3 v1 = new bai3();
          // v1.nhap();
        
           
           
           bai3 v2 = new bai3("khoa","098979");
            v2.xuat();
    }
}

