package bai_ck;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static DSSach ds = new DSSach();

    public static void main(String[] args) {
        int chon = -1;
        do {
            System.out.println("\n--------QUAN LY SACH THU VIEN---------");
            System.out.println("1. Nhap danh sach sach");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Them sach giao khoa");
            System.out.println("4. Xoa sach");
            System.out.println("5. Cap nhat sach");
            System.out.println("6. Xuat danh sach sach");
            System.out.println("7. Thong ke theo loai sach");
            System.out.println("8. Trung binh don gia sach tham khao");
            System.out.println("9. Xuat sach giao khoa theo NXB");
            System.out.println("10. Tinh tong tien");
            System.out.println("11. Tim sach");
            System.out.println("12. Ghi file");
            System.out.println("13. Doc file");
            System.out.println("0. Thoat");
            try {
                chon = Integer.parseInt(nhap("Chon: "));
                switch (chon) {
                    case 1: nhapDanhSach(); break;
                    case 2: them("2"); break;
                    case 3: them("1"); break;
                    case 4: ds.xoaSach(nhap("Ma sach: ")); break;
                    case 5: capNhat(); break;
                    case 6: ds.hienThi(); break;
                    case 7: ds.thongKe(); break;
                    case 8: ds.trungBinhDonGiaTK(); break;
                    case 9: ds.xuatGiaoKhoaTheoNXB(nhap("Nha xuat ban: ")); break;
                    case 10: ds.tinhTongTien(); break;
                    case 11: System.out.println(ds.timKiemSach(nhap("Ma sach: "))); break;
                    case 12: ds.ghiFile(); break;
                    case 13: ds.docFile(); break;
                    case 0: break;
                    default: System.out.println("Lua chon khong hop le!");
                }
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        } while (chon != 0);
    }

    static String nhap(String loiNhac) {
        System.out.print(loiNhac);
        return sc.nextLine();
    }

    static void nhapDanhSach() {
        int n = Integer.parseInt(nhap("So quyen sach: "));
        for (int i = 0; i < n; i++) {
            them(nhap("Loai (1:Sach Giao khoa, 2:Sach Tham khao): "));
        }
    }

    static void them(String loai) {
        String maSach = nhap("Ma sach: ");
        String tieuDe = nhap("Tieu de: ");
        String tacGia = nhap("Tac gia: ");
        int nam = Integer.parseInt(nhap("Nam xuat ban: "));
        int soLuong = Integer.parseInt(nhap("So luong: "));
        double donGia = Double.parseDouble(nhap("Don gia: "));
        String ngayNhap = nhap("Ngay nhap (ngay/thang/nam): ");
        String nxb = nhap("Nha xuat ban: ");

        if (loai.equals("1")) {
            String tinhTrang = nhap("Tinh trang (moi/cu): ");
            ds.themSach(maSach, tieuDe, tacGia, nam, soLuong, donGia, ngayNhap, nxb, tinhTrang);
        } else {
            double thue = Double.parseDouble(nhap("Thue: "));
            ds.themSach(maSach, tieuDe, tacGia, nam, soLuong, donGia, ngayNhap, nxb, thue);
        }
    }

    static void capNhat() {
        String maSach = nhap("Ma sach: ");
        int soLuong = Integer.parseInt(nhap("So luong moi: "));
        double donGia = Double.parseDouble(nhap("Don gia moi: "));
        ds.capNhatSach(maSach, soLuong, donGia);
    }
}
