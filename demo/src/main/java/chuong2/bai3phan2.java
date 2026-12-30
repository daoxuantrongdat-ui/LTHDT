package chuong2;
import java.util.ArrayList;
import java.util.Scanner;

public class bai3phan2 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> dsSV = new ArrayList<>();

        //Nhập số lượng sinh viên 
        System.out.print("Nhap so luong sinh vien n: ");
        int n = sc.nextInt();
        sc.nextLine(); // Xử lý trôi lệnh (đọc bỏ ký tự Enter thừa)

        //Nhập họ tên từng sinh viên và lưu vào ArrayList
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten sinh vien :" ;
            dsSV.add(sc.nextLine());
        }

        //Hiển thị 
        System.out.println("\nDanh sach sinh vien:");
        for (int i = 0; i < dsSV.size(); i++) {
            System.out.println((i + 1) + ": " + dsSV.get(i));
        }

        //xuất tổng số sinh viên 
        System.out.println("Tong so sinh vien: " + dsSV.size());
    }
}