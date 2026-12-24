package chuong2;

import java.util.Scanner;
public class bai4 {
    String ten ;
    double diemToan ;
    double diemHoa ;
//constructor
bai4(){
    String ten = "" ;
    double diemToan = 0 ;
    double diemHoa = 0 ;
}
bai4( String t , double dt, double dh){
    String ten = t ;
    double diemToan = dt ;
    double diemHoa = dh ;
}
//điểm trung bình
public double diemtrungbinh(){
    return  (this.diemToan + this.diemHoa)/2 ;
}
//nhập
public void nhap(){
Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten: ");
        this.ten = sc.nextLine();
        System.out.print("Nhap diem Toan: ");
        this.diemToan = sc.nextDouble();
        System.out.print("Nhap diem Hoa: ");
        this.diemHoa = sc.nextDouble();
}
//chạy nè
public static void main(String[] args) {
    bai4 v1 = new bai4();
    v1.nhap();
    v1.diemtrungbinh();
    System.out.print(" ten : "+ v1.ten+ " DTB "+ v1.diemtrungbinh());
}
}
