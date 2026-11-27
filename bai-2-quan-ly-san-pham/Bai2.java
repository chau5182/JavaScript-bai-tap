import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        String tenSanPham = scanner.nextLine();

        System.out.print("Nhap gia san pham: ");
        double giaSanPham = scanner.nextDouble();

        System.out.print("Nhap so luong: ");
        int soLuong = scanner.nextInt();

        double thanhTien = giaSanPham * soLuong;

        System.out.println("\n--- Thong tin san pham ---");
        System.out.println("Ten san pham: " + tenSanPham);
        System.out.println("Gia san pham: " + giaSanPham);
        System.out.println("So luong: " + soLuong);
        System.out.println("Thanh tien: " + thanhTien);

        scanner.close();
    }
}
