package chuong2;

public class bai1 {
    // Khai báo thuộc tính
    int x;
    int y;

    // Constructor: Khởi tạo giá trị ban đầu bằng 0
    public bai1() {
        x = 0;
        y = 0;
    }

    // Khởi gán: Gán giá trị thông qua tham số
    public bai1(int a, int b) {
        x = a;
        y = b;
    }

    // Di chuyển: Cộng thêm giá trị của tham số
    public void di_chuyen(int dx, int dy) {
        x += dx;
        y += dy;
    }

    // Hiển thị: In giá trị ra màn hình console
    public void hien_thi() {
        System.out.println("Toa do: (x, y) = (" + x + ", " + y + ")");
    }
}
