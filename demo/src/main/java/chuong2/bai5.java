package chuong2;

import java.util.Scanner;

public class bai5 {
// Thuộc tính
     public int Dai;
     public int Rong;
//Constructor
    public bai5() {
        this.Dai = 0;
        this.Rong = 0;
}   
    public bai5(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }
//phương thức
    public void nhap_hcn() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu dai : ");
        this.Dai = sc.nextInt();
        System.out.print("Nhap chieu rong : ");
        this.Rong = sc.nextInt();
    }
    public int dientich() {
        return this.Dai * this.Rong;
    }
//
    public void isSquare() {
        if (this.Dai == this.Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }
    public static void main(String[] args) {
        bai5 v1 = new bai5(5, 5);
        System.out.println("Dien tich hinh la : " + v1.dientich());
        v1.isSquare();
    }
}
