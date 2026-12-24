package chuong2;

public class bai11 {
//thuôc tính 
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;
    //constructor
    public bai11() {
    }

    public bai11(String maSanPham, String tenSanPham, double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }
    // Getter & Setter
    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("khong hop le");
        }
    }
    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }
     public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("khong hop le");
        }
    }
    //phương thức
    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }
     public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("khong hop le");
        } else if (soLuongBan <= soLuongTonKho) {
            soLuongTonKho -= soLuongBan;
            System.out.println("da ban duoc : " + soLuongBan + " ton kho con : " + soLuongTonKho);
        } else {
            System.out.println("khong hop le");
        }
    }

    public static void main(String[] args) {
        bai11 sp = new bai11("1212", "tivi", 500000, 10);
        System.out.println("Tong gia tri ton kho: " + sp.tinhTongGiaTriTonKho());
        sp.banHang(4);
        System.out.println("Tong gia tri ton kho sau ban : " + sp.tinhTongGiaTriTonKho());
    }

}