package chuong2;

import java.util.Scanner;

public class bai2 {
// thuộc tính 
    String HoTen;
    int cccd;
// tạo constructor
    public bai2() {
        this.HoTen = "";
        this.cccd = 0;
    }

    public bai2(String ht, int CCCD) {
        this.HoTen = ht;
        this.cccd = CCCD;
    }
//tạo nhập xuất
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap ten");
        HoTen = sc.nextLine();
        System.out.println("nhap cccd");
        cccd = sc.nextInt();
    }

    public void xuat() {
        System.out.println("ho va ten : " + HoTen + " cccd : " + cccd);
    }
// chạy nè
    public static void main(String[] args) {
        bai2 v = new bai2();
        v.nhap();
        v.xuat();
    }

}
