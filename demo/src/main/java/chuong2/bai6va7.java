package chuong2;

import java.util.Scanner;

public class bai6va7 {
    private String tenSp;
    private double donGia;
    private double giamGia;

    public double getThueNhapKhau() {
        return this.donGia * 0.1;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ten san pham: ");
        this.tenSp = sc.nextLine();
        System.out.print("Nhap don gia: ");
        this.donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap giam gia: ");
        this.giamGia = Double.parseDouble(sc.nextLine());
    }

    public void xuat() {
        System.out.println("Ten san pham: " + this.tenSp);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("Giam gia: " + this.giamGia);
        System.out.println("Thue nhap khau: " + this.getThueNhapKhau());
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        bai6va7 sp1 = new bai6va7();
        System.out.println("--- Nhap san pham 1 ---");
        sp1.nhap(sc);

        bai6va7 sp2 = new bai6va7();
        System.out.println("--- Nhap san pham 2 ---");
        sp2.nhap(sc);

        System.out.println("--- Thong tin san pham 1 ---");
        sp1.xuat();
        System.out.println("--- Thong tin san pham 2 ---");
        sp2.xuat();

        
    }
}

