package chuong2;

public class bai12 {
    private double chieuDai = 1.0;
    private double chieuRong = 1.0;

    //constructor
    public bai12() {
    }
    public bai12(double chieuDai, double chieuRong) {
        setChieuDai(chieuDai);
        setChieuRong(chieuRong);
    }
    // Getter & Setter
    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double chieuDai) {
        if (chieuDai > 0) {
            this.chieuDai = chieuDai;
        } else {
            System.out.println("khong hop le");
        }
    }
    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double chieuRong) {
        if (chieuRong > 0) {
            this.chieuRong = chieuRong;
        } else {
            System.out.println("khong hop le");
        }
    }
    //phuong thuc
    public double tinhChuVi() {
        return (chieuDai + chieuRong) * 2;
    }
    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }
    public boolean kiemTraHinhVuong() {
        return chieuDai == chieuRong;
    }
     //chạy nè
    public static void main(String[] args) {
        bai12 v1 = new bai12(5.0, 5.0);
        System.out.println("Chu vi: " + v1.tinhChuVi());
        System.out.println("Dien tich : " + v1.tinhDienTich());
        System.out.println("phai hinh vuong khong :" + v1.kiemTraHinhVuong());
    }
}

