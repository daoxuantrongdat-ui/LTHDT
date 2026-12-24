package chuong2;

import java.util.Scanner;

public class bai3 {
// thuộc tính
    int x;
    int y;
//constructor
    public bai3(){
    this.x = 0;
    this.y = 0;
    }
    public bai3(int x, int y){
    this.x = x;
    this.y = y;
    }
// tạo nhập xuất
    public void nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("x= :");
        this.x = sc.nextInt();
        System.out.println("y =:");
        this.y = sc.nextInt();
    }
    public void xuat(){
        System.out.println(" x = :"+x);
        System.out.println(" y = :"+y);
        
    } 
// tính tổng
    public int tinhtong(){
    return this.x + this.y;
    }
//chạy nè
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        bai3 v1 = new bai3(2,3);
        v1.tinhtong();
        System.out.println(" tong = :"+ v1.tinhtong());
    }
}

