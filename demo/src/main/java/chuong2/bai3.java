package chuong2;

import java.util.Scanner;

public class bai3 {
    //thuộc tính
    private int x;
    private int y;
    //constructor
public bai3(int x, int y) {
        this.x = x;
        this.y = y;
    }
public int tinhTong() {
        return this.x + this.y;
    }
    public static void main(String[] args) {
        //cho phep nhap tu ban phim
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap x: ");
        int x = sc.nextInt();
        System.out.print("Nhap y: ");
        int y = sc.nextInt();
        //tạo đối tượng của class va in ra ket qua
        bai3 v1 = new bai3(x, y);
        System.out.println("Tong x + y la : " + v1.tinhTong());
    }
}
