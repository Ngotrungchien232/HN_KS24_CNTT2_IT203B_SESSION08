package Ex05;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo thiết bị & Cảm biến
        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();
        TemperatureSensor sensor = new TemperatureSensor();

        // 2. Thiết lập mạng lưới Observer (Quạt và AC lắng nghe Cảm biến)
        sensor.attach(fan);
        sensor.attach(ac);

        // 3. Đóng gói các lệnh đơn
        Command turnOffLight = new LightOffCommand(light);
        Command setAC28 = new ACSetTempCommand(ac, 28);
        Command setFanLow = new FanSetLowCommand(fan);

        // 4. Gom vào Macro Command (Kịch bản ngủ)
        Command sleepModeMacro = new SleepModeCommand(Arrays.asList(turnOffLight, setAC28, setFanLow));

        // 5. Menu Console
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- BẢNG ĐIỀU KHIỂN NHÀ THÔNG MINH ---");
            System.out.println("1. Kích hoạt chế độ ngủ (Macro Command)");
            System.out.println("2. Giả lập nhiệt độ môi trường thay đổi (Observer)");
            System.out.println("3. Xem trạng thái thiết bị");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = scanner.nextInt();

            if (choice == 1) {
                // Chỉ cần 1 nút bấm (execute), 3 thiết bị đồng loạt hoạt động
                sleepModeMacro.execute();
            }
            else if (choice == 2) {
                System.out.print("Nhập nhiệt độ môi trường mới: ");
                int newTemp = scanner.nextInt();
                sensor.setTemperature(newTemp);
            }
            else if (choice == 3) {
                System.out.println("\n--- TRẠNG THÁI HIỆN TẠI ---");
                System.out.println("Đèn: " + light.getStatus());
                System.out.println("Quạt: " + fan.getStatus());
                System.out.println("Điều hòa: " + ac.getStatus());
            }
            else if (choice == 4) {
                System.out.println("Kết thúc chương trình.");
                break;
            }
        }
        scanner.close();
    }
}