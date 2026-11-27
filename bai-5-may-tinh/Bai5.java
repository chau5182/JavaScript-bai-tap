import java.util.Scanner;

public class Bai5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so thu nhat: ");
        double a = scanner.nextDouble();

        System.out.print("Nhap phep tinh (+, -, *, /): ");
        char phepTinh = scanner.next().charAt(0);

        System.out.print("Nhap so thu hai: ");
        double b = scanner.nextDouble();

        double ketQua;

        switch (phepTinh) {
            case '+':
                ketQua = a + b;
                break;
            case '-':
                ketQua = a - b;
                break;
            case '*':
                ketQua = a * b;
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Khong the chia cho 0!");
                    scanner.close();
                    return;
                }
                ketQua = a / b;
                break;
            default:
                System.out.println("Phep tinh khong hop le!");
                scanner.close();
                return;
        }

        System.out.println("Ket qua: " + ketQua);

        scanner.close();
    }
}
