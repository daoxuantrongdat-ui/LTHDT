package chuong2;

import java.util.Scanner;
//Bài 3.
//Viết chương trình xây dựng lớp phép tính gồm 2 thuộc tính x và y số nguyên, một
//constructor nhận 2 tham số truyền vào và khởi tạo giá trị cho thuộc tính của class, một
//phương thức tính tổng 2 số. Trong hàm main cho phép người dùng nhập vào giá trị của x,
//y sau đó tính tổng 2 số và in ra màn hình console
public class bai4 {
    int x ;
    int y ;
    public bai4(){
        x = 4;
        y= 5 ;
    }
    public bai4(int a , int b){
        x = a;
        y = b;
    }
    public void nhap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("hay nhap x di :");
        x = sc.nextInt();
         System.out.println("hay nhap y di :");
         y = sc.nextInt();
    }
    public int tong(){
       int tong = x+y ;
       return tong ;
    }
    public static void main(String[]args){
      Scanner sc = new Scanner(System.in);
     
      bai4 v1 = new bai4();
      v1.nhap();
      System.out.println("tong x+y:"+v1.tong());
}
}
