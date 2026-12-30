package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai5phan2 {
   
// Khai báo dùng chung cho toàn bộ các hàm trong class
    static ArrayList<String> ds = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    //nhap
    public static void nhap(){
        System.out.println("nhap so luong phan tu n :");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("nhap ho va ten : ");
            String hoTen = sc.nextLine();
            ds.add(hoTen);
        }
    }
    //xuat
    public static void xuat(){
        System.out.println("\ndanh sach sinh vien  :");
        for(String so : ds ){
        System.out.println(so); 
    }
}
    //xuat ngẫu nhiên
    public static void xuatngaunhien(){
           Collections.shuffle(ds);
          System.out.println("dan sach ngau nhien la :"); 
          xuat();
    }
    //Sắp xếp giảm dần và xuất danh sách
    public static void sapXepGiamDan() {
        Collections.sort(ds);
        Collections.reverse(ds);
        System.out.println("\ndanh sach giam dan la :");
        xuat();
    }
    //nhap ten tu ban phim va xoa 
    public static void xoaTheoTen() {
        System.out.print("Nhap ten can xoa : ");
        String tenCanXoa = sc.nextLine();
        boolean timThay = false;
        for (String ten : ds) {
            if (ten.equalsIgnoreCase(tenCanXoa)) {
                ds.remove(ten);
                timThay = true;
                System.out.println("da xoa khoi danh sach");
                break; // Ngắt vòng lặp 
               }
            }
           if (!timThay) {
            System.out.println("khong tim thay");  
        }
    }
     public static void main(String[] args) {
        int n;
        do {
            
            System.out.println("1. Nhap danh sach ho va ten");
            System.out.println("2. Xuat danh sach vua nhap");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat danh sach");
            System.out.println("5. Tim va xoa ho ten nhap tu ban phim");
            System.out.print("Chon chuc nang (1-6): ");
            n = sc.nextInt();
            sc.nextLine();
            switch (n) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    xuatngaunhien();
                    break;
                case 4:
                    sapXepGiamDan();
                    break;
                case 5:
                    xoaTheoTen();
                    break;
                case 6:
                    System.out.println("\nket thuc ");
                    break;
                default:
                    System.out.println("\nkhong hop le");
            }
        } while (n != 6);
    }
}
