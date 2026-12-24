package chuong2;

public class bai9 {
  private String tenSp;
    private double donGia;
    private double giamGia;

    public bai9() {
    }

    public bai9(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public String getTenSp() {
        return tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia >= 0) {
            this.donGia = donGia;
        }
    }

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        if (giamGia >= 0) {
            this.giamGia = giamGia;
        }
    }

    private double getThueNhapKhau() {
        return this.donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Ten SP: " + tenSp + " | Don gia: " + donGia
                + " | Giam gia: " + giamGia + " | Thue: " + getThueNhapKhau());
    }
    public static void main(String[] args) {
        bai9 v1 = new bai9();
        v1.xuat();
    }
}  

