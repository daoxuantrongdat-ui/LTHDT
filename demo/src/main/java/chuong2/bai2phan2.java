package chuong2;
import java.util.ArrayList;
import java.util.Scanner;
public class bai2phan2 {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> ds = new ArrayList<>();

        System.out.print("Nhap so luong n : ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu ");
            ds.add(sc.nextDouble());
        }

        //Xuất danh sách
        System.out.println("Danh sach vua nhap: " + ds);

        //Tính tổng các phần tử
        double tong = 0;
        for (int i = 0; i < ds.size(); i++) {
            tong += ds.get(i);
        }
        System.out.println("Tong cac phan tu: " + tong);

        //trung bình cộng 
        if (ds.size() > 0) {
            double trungBinh = tong / ds.size();
            System.out.println("Trung binh cong: " + trungBinh);
        } else {
            System.out.println("khong hop le");
        }
    }
}
