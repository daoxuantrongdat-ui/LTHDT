package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai4phan2 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();

        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu : ");
            ds.add(sc.nextInt());
        }

        //Sắp xếp tăng dần
        Collections.sort(ds);
        //xuất kết quả tăng dần
        System.out.println("Danh sach tang dan: " + ds);

        //Sắp xếp giảm dần
        Collections.reverse(ds);
        //xuât kết quả giảm dần
        System.out.println("Danh sach giam dan: " + ds);
    }
}


