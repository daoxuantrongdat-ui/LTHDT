package chuong2;

public class bai13 {
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;
    //constructor
    public bai13() {
    }
    public bai13(String maNhanVien, String hoTen, double luongCoBan, int soNgayCong) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
        setLuongCoBan(luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    // Getter & Setter
    public String getMaNhanVien() {
        return maNhanVien;
    }
    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public double getLuongCoBan() {
        return luongCoBan;
    }
    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        } else {
            System.out.println("khong hop le");
        }
    }
    public int getSoNgayCong() {
        return soNgayCong;
    }
    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 31) {
            this.soNgayCong = soNgayCong;
        } else {
            System.out.println("khong hop le");
        }
    }
    //phương thức
    public double tinhLuongThucLinh() {
        return (luongCoBan * soNgayCong) / 26;
    }

    public void hienthi() {
        System.out.println("Ma nhan vien : " + maNhanVien);
        System.out.println("ho va ten : " + hoTen);
        System.out.println("luong co ban : " + luongCoBan);
        System.out.println("so ngay cong : " + soNgayCong);
        System.out.printf("Luong thuc lanh :"+ tinhLuongThucLinh());
        
    }

    public static void main(String[] args) {
        bai13 v1 = new bai13("1111", "Trần Thị B", 5000 , 24);
        v1.hienthi();
    }
}

