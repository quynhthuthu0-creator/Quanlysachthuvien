package bai_ck;

import java.time.Year;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;
    private double donGia;
    private String ngayNhap;
    private String nhaXuatBan;

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                int soLuong, double donGia, String ngayNhap, String nhaXuatBan) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
        this.donGia = donGia;
        this.ngayNhap = ngayNhap;
        this.nhaXuatBan = nhaXuatBan;
    }

    public abstract int getLoaiSach();

    public String getMaSach() { return maSach; }
    public String getTieuDe() { return tieuDe; }
    public String getTacGia() { return tacGia; }
    public int getNamXuatBan() { return namXuatBan; }
    public int getSoLuong() { return soLuong; }
    public double getDonGia() { return donGia; }
    public String getNgayNhap() { return ngayNhap; }
    public String getNhaXuatBan() { return nhaXuatBan; }

    public void setMaSach(String maSach) { this.maSach = maSach; }
    public void setTieuDe(String tieuDe) { this.tieuDe = tieuDe; }
    public void setTacGia(String tacGia) { this.tacGia = tacGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
    public void setNgayNhap(String ngayNhap) { this.ngayNhap = ngayNhap; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    public void setNamXuatBan(int namXuatBan) {
        if (namXuatBan < 1500 || namXuatBan > Year.now().getValue()) {
            throw new IllegalArgumentException("Nam xuat ban khong hop le");
        }
        this.namXuatBan = namXuatBan;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am");
        }
        this.soLuong = soLuong;
    }

    public String toFile() {
        return maSach + "\n"+ tieuDe+ "\n"+tacGia + "\n" + namXuatBan + "\n"
                +soLuong + "\n" + donGia +"\n" + ngayNhap+ "\n" + nhaXuatBan;
    }

    @Override
    public String toString() {
        return maSach +" | " + tieuDe + " | "+ tacGia +" | " + namXuatBan
                +" | SL: " +soLuong+" | Don gia: "+ donGia
                + " | Ngay nhap: "+ ngayNhap +" | NXB: " + nhaXuatBan;
    }
}
