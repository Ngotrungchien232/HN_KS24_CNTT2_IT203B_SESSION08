package Ex02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo các thiết bị đơn lẻ
        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        // 2. Khởi tạo Cảm biến thông qua Adapter
        OldThermometer oldSensor = new OldThermometer();
        TemperatureSensor adapterSensor = new ThermometerAdapter(oldSensor);

        // 3. Giao tất cả cho Quản gia (Facade)
        SmartHomeFacade facade = new SmartHomeFacade(light, fan, ac, adapterSensor);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- BẢNG ĐIỀU KHIỂN NHÀ THÔNG MINH ---");
            System.out.println("1. Xem nhiệt độ");
            System.out.println("2. Chế độ rời nhà");
            System.out.println("3. Chế độ ngủ");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = scanner.nextInt();

            if (choice == 1) {
                facade.printCurrentTemperature();
            }
            else if (choice == 2) {
                facade.leaveHome();
            }
            else if (choice == 3) {
                facade.sleepMode();
            }
            else if (choice == 4) {
                System.out.println("Đã tắt bảng điều khiển.");
                break;
            }
        }
        scanner.close();
    }
}