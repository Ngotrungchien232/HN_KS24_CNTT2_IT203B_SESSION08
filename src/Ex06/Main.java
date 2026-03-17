package Ex06;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- HỆ THỐNG BÁN HÀNG ĐA KÊNH ---");
            System.out.println("1. Chọn kênh Website");
            System.out.println("2. Chọn kênh Mobile App");
            System.out.println("3. Thêm kênh Kiosk (Kiểm chứng OCP)");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 4) break;

            SalesChannelFactory factory = null;
            if (choice == 1) {
                System.out.println("Bạn đã chọn kênh Website");
                factory = new WebsiteFactory();
            } else if (choice == 2) {
                System.out.println("Bạn đã chọn kênh Mobile App");
                factory = new MobileAppFactory();
            } else if (choice == 3) {
                System.out.println("Bạn đã chọn kênh Kiosk mới");
                factory = new KioskFactory();
            }

            if (factory != null) {
                System.out.print("Tên sản phẩm: "); String productName = scanner.nextLine();
                System.out.print("Giá (VND): "); double price = scanner.nextDouble();
                System.out.print("Số lượng: "); int qty = scanner.nextInt();

                OrderService service = new OrderService(factory);
                service.processOrder(productName, price, qty);
            }
        }
        scanner.close();
    }
}