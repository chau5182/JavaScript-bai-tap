import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ten mat hang: ");
        String tenMatHang = scanner.nextLine();

        System.out.print("Nhap don gia: ");
        double donGia = scanner.nextDouble();

        System.out.print("Nhap so luong: ");
        int soLuong = scanner.nextInt();

        double thanhTien = donGia * soLuong;
        double giamGia = 0;

        if (thanhTien >= 1000000) {
            giamGia = thanhTien * 0.10;
        } else if (thanhTien >= 500000) {
            giamGia = thanhTien * 0.05;
        }

        double tongTien = thanhTien - giamGia;

        System.out.println("\n--- Hoa don ---");
        System.out.println("Mat hang: " + tenMatHang);
        System.out.println("Thanh tien: " + thanhTien);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Tong tien phai tra: " + tongTien);

        scanner.close();
    }
}
