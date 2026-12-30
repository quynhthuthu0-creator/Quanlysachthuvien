package bai_ck;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        int soLuong, double donGia, String ngayNhap, String nhaXuatBan,
                        String tinhTrang) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia, ngayNhap, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }

    @Override
    public int getLoaiSach() {
        return 1;
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        } else {
            return getSoLuong() * getDonGia() * 0.5;
        }
    }

    @Override
    public String toFile() {
        return "GK\n" + super.toFile() + "\n" + tinhTrang;
    }

    @Override
    public String toString() {
        return "Giao khoa: " + super.toString() +" | " + tinhTrang
                + " | Thanh tien: "+ tinhThanhTien();
    }
}
