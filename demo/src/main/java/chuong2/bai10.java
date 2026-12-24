package chuong2;

public class bai10 {
 //thuộc tính
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    // Constructor 
    public bai10() {
    }
    public bai10(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    // Getter & Setter
    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("tuoi khong hop le");
        }
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("diem khong hop le");
        }
    }

    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8.0) return "Gioi";
        if (diemTrungBinh >= 6.5) return "Kha";
        if (diemTrungBinh >= 5.0) return "Trung binh";
        return "Yeu";
    }

    public void xuat() {
        System.out.println("MSSV : " + maSinhVien
                + " Ho ten: " + hoTen
                + " tuoi : " + tuoi
                + " DTB : " + diemTrungBinh
                + " xep loai : " + xepLoaiHocLuc());
    }
    //chạy nè
    public static void main(String[] args) {
        bai10 sv = new bai10("SV01", "nguyen thi A", 20, 8.2);
        sv.xuat();

        sv.setTuoi(20); // Kiểm tra báo lỗi
        sv.setDiemTrungBinh(9); // Kiểm tra báo lỗi
    }

}   

