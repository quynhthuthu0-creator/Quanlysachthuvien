package bai_ck;

import java.io.*;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public void themSach(Sach s) {
        ds.add(s);
    }

    public void themSach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                         int soLuong, double donGia, String ngayNhap, String nhaXuatBan,
                         double thue) {
        themSach(new SachThamKhao(maSach, tieuDe, tacGia, namXuatBan,
                soLuong, donGia, ngayNhap, nhaXuatBan, thue));
    }

    public void themSach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                         int soLuong, double donGia, String ngayNhap, String nhaXuatBan,
                         String tinhTrang) {
        themSach(new SachGiaoKhoa(maSach, tieuDe, tacGia, namXuatBan,
                soLuong, donGia, ngayNhap, nhaXuatBan, tinhTrang));
    }

    public Sach timKiemSach(String maSach) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        throw new NullPointerException("Khong tim thay sach");
    }

    public void xoaSach(String maSach) {
        ds.remove(timKiemSach(maSach));
    }

    public void capNhatSach(String maSach, int soLuong, double donGia) {
        Sach s = timKiemSach(maSach);
        s.setSoLuong(soLuong);
        s.setDonGia(donGia);
    }

    public void hienThi() {
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    public void thongKe() {
        double tongGK = 0;
        double tongTK = 0;
        for (Sach s : ds) {
            if (s.getLoaiSach() == 1) {
                tongGK = tongGK + s.tinhThanhTien();
            } else {
                tongTK = tongTK + s.tinhThanhTien();
            }
        }
        System.out.println("Tong tien sach giao khoa: " + tongGK);
        System.out.println("Tong tien sach tham khao: " + tongTK);
    }

    public void trungBinhDonGiaTK() {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s.getLoaiSach() == 2) {
                tong = tong + s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Khong co sach tham khao");
        } else {
            System.out.println("Don gia trung binh sach tham khao: " + tong / dem);
        }
    }

    public void tinhTongTien() {
        double tong = 0;
        for (Sach s : ds) {
            tong = tong + s.tinhThanhTien(); // da hinh
        }
        System.out.println("Tong tien tat ca sach: " + tong);
    }

    public void xuatGiaoKhoaTheoNXB(String nhaXuatBan) {
        for (Sach s : ds) {
            if (s.getLoaiSach() == 1 && s.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {
                System.out.println(s);
            }
        }
    }

    public void ghiFile() throws IOException {
        FileWriter fw = new FileWriter("SACH.TXT");
        BufferedWriter bw = new BufferedWriter(fw);
        for (Sach s : ds) {
            bw.write(s.toFile());
            bw.newLine();
        }
        bw.close();
    }

    public void docFile() throws IOException {
        FileReader fr = new FileReader("SACH.TXT");
        BufferedReader br = new BufferedReader(fr);
        ds.clear();
        String loai;
        while ((loai = br.readLine()) != null) {
            String maSach = br.readLine();
            String tieuDe = br.readLine();
            String tacGia = br.readLine();
            String nam = br.readLine();
            String soLuong = br.readLine();
            String donGia = br.readLine();
            String ngayNhap = br.readLine();
            String nxb = br.readLine();
            String cuoi = br.readLine(); // tinh trang hoac thue

            // Kiem tra du lieu: sach nao sai thi bao va bo qua
            try {
                if (loai.equals("GK")) {
                    themSach(maSach, tieuDe, tacGia, Integer.parseInt(nam),
                            Integer.parseInt(soLuong), Double.parseDouble(donGia),
                            ngayNhap, nxb, cuoi);
                } else {
                    themSach(maSach, tieuDe, tacGia, Integer.parseInt(nam),
                            Integer.parseInt(soLuong), Double.parseDouble(donGia),
                            ngayNhap, nxb, Double.parseDouble(cuoi));
                }
            } catch (Exception e) {
                System.out.println("Du lieu bi sai o sach: " + maSach);
            }
        }
        br.close();
    }
}
