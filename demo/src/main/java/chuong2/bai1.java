package chuong2;

public class bai1 {
    // Khai báo thuộc tính
    int x;
    int y;

    // Constructor k tham so
    public bai1() {
        x = 0;
        y = 0;
    }

    // Constructor co tham so
    public bai1(int a, int b) {
        x = a;
        y = b;
    }

    // Di chuyển Cộng thêm giá trị
    public void dichuyen(int dx, int dy) {
        x += dx;
        y += dy;
    }

    // Hiển thị in giá tri
    public void hien_thi() {
        System.out.println("Toa do (x, y) = (" + x + ", " + y + ")");
    }
    public static void main(String[] args) {
        bai1 v1 = new bai1(2,3);
        //v1.hien_thi();
        v1.dichuyen(2,3);
        v1.hien_thi();
    }
}
