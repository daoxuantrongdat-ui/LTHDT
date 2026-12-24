package chuong2;

public class bai8 {
   private String tenSp;
    private double donGia;
    private double giamGia;

    public bai8(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public bai8(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    private double getThueThuNhap() {
        return this.donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Ten SP: " + tenSp + " | Don gia: " + donGia
                + " | Giam gia: " + giamGia + " | Thue: " + getThueThuNhap());
    }

    public static void main(String[] args) {
        bai8 sp1 = new bai8("Laptop", 15000, 1500);
        bai8 sp2 = new bai8("Chuot", 500);

        sp1.xuat();
        sp2.xuat();
    }
} 

