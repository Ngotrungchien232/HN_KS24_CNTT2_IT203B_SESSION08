package Ex01;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Device> devices = new ArrayList<>();

        while (true) {
            System.out.println("\n--- HỆ THỐNG NHÀ THÔNG MINH ---");
            System.out.println("1. Kết nối phần cứng");
            System.out.println("2. Tạo thiết bị mới");
            System.out.println("3. Bật thiết bị cuối cùng vừa tạo");
            System.out.println("4. Tắt thiết bị cuối cùng vừa tạo");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                // Sử dụng Singleton: Dù gọi bao nhiêu lần cũng chỉ trả về 1 object
                HardwareConnection connection = HardwareConnection.getInstance();
                connection.connect();
            }
            else if (choice == 2) {
                System.out.println("Chọn loại: 1. Đèn, 2. Quạt, 3. Điều hòa");
                System.out.print("Chọn: ");
                int type = scanner.nextInt();

                DeviceFactory factory = null;
                if (type == 1) factory = new LightFactory();
                else if (type == 2) factory = new FanFactory();
                else if (type == 3) factory = new AirConditionerFactory();

                if (factory != null) {
                    // Gọi nhà máy sản xuất thiết bị (Factory Method)
                    Device newDevice = factory.createDevice();
                    devices.add(newDevice);
                } else {
                    System.out.println("Lựa chọn không hợp lệ!");
                }
            }
            else if (choice == 3) {
                if (!devices.isEmpty()) {
                    Device lastDevice = devices.get(devices.size() - 1);
                    lastDevice.turnOn();
                } else {
                    System.out.println("Chưa có thiết bị nào được tạo!");
                }
            }
            else if (choice == 4) {
                if (!devices.isEmpty()) {
                    Device lastDevice = devices.get(devices.size() - 1);
                    lastDevice.turnOff();
                } else {
                    System.out.println("Chưa có thiết bị nào được tạo!");
                }
            }
            else if (choice == 5) {
                System.out.println("Thoát chương trình.");
                break;
            }
        }
        scanner.close();
    }
}