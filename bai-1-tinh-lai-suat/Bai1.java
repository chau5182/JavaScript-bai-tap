import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so tien gui: ");
        double tienGui = scanner.nextDouble();

        System.out.print("Nhap lai suat (%/nam): ");
        double laiSuat = scanner.nextDouble();

        System.out.print("Nhap so nam gui: ");
        int soNam = scanner.nextInt();

        double tienLai = tienGui * laiSuat / 100 * soNam;
        double tongTien = tienGui + tienLai;

        System.out.println("Tien lai: " + tienLai);
        System.out.println("Tong tien nhan duoc: " + tongTien);

        scanner.close();
    }
}
