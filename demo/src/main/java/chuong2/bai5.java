package chuong2;

import java.util.Scanner;

public class bai5 {
    int Dai;
    int Rong;

    public bai5() {
        this.Dai = 0;
        this.Rong = 0;
    }

    public bai5(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu dai: ");
        this.Dai = sc.nextInt();
        System.out.print("Nhap chieu rong: ");
        this.Rong = sc.nextInt();
    }

    public int dientich() {
        return this.Dai * this.Rong;
    }

    public void xuat() {
        if (this.Dai == this.Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }
//chạy nè
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        bai5 v1 = new bai5();
        v1.nhap();
        System.out.println("Dien tich: " + v1.dientich());
        v1.dientich();
        
    }
}

