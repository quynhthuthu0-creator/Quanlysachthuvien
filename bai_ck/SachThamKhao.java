package bai_ck;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        int soLuong, double donGia, String ngayNhap, String nhaXuatBan,
                        double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia, ngayNhap, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() { return thue; }
    public void setThue(double thue) { this.thue = thue; }

    @Override
    public int getLoaiSach() {
        return 2;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFile() {
        return "TK\n" + super.toFile() + "\n" + thue;
    }

    @Override
    public String toString() {
        return "Tham khao: " + super.toString() + " | Thue: " + thue
                +" | Thanh tien: " + tinhThanhTien();
    }
}
