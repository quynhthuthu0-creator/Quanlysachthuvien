package bttuan_7;


import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {

        ArrayList<Sach> danhSach = new ArrayList<>();

        Sach s1 = new Sach("S01", "Lap trinh Java", "Nguyen Van A", 2024, 10);
        Sach s2 = new Sach("S02", "Co so du lieu", "Tran Van B", 2023, 15);
        Sach s3 = new Sach("S03", "Lap trinh C", "Le Van C", 2022, 20);

        danhSach.add(s1);
        danhSach.add(s2);
        danhSach.add(s3);

        for (Sach s : danhSach) {
            s.hienThiThongTin();
            System.out.println("--------------------");
        }

        // Thay doi thong tin sach
        s1.setSoLuong(25);
        System.out.println("So luong sach sau khi cap nhat: " + s1.getSoLuong());
    }
}
