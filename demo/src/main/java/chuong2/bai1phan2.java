package chuong2;
import java.util.ArrayList;
import java.util.Scanner;
public class bai1phan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();

        //nhập số nguyên từ bàn phím
        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so nguyen : " );
            ds.add(sc.nextInt());
        }

        //Hiển thị danh sách vừa nhập
        System.out.println("Danh sach vua nhap: " + ds);

        //Hiển thị số lượng phần tử trong danh sách
        System.out.println("So luong phan tu trong danh sach: " + ds.size());
    }
}
