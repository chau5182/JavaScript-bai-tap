import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ho ten sinh vien: ");
        String hoTen = scanner.nextLine();

        System.out.print("Nhap diem Toan: ");
        double toan = scanner.nextDouble();

        System.out.print("Nhap diem Van: ");
        double van = scanner.nextDouble();

        System.out.print("Nhap diem Anh: ");
        double anh = scanner.nextDouble();

        double diemTrungBinh = (toan + van + anh) / 3;

        String xepLoai;

        if (diemTrungBinh >= 8) {
            xepLoai = "Gioi";
        } else if (diemTrungBinh >= 6.5) {
            xepLoai = "Kha";
        } else if (diemTrungBinh >= 5) {
            xepLoai = "Trung binh";
        } else {
            xepLoai = "Yeu";
        }

        System.out.println("\n--- Ket qua ---");
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Diem trung binh: " + diemTrungBinh);
        System.out.println("Xep loai: " + xepLoai);

        scanner.close();
    }
}
