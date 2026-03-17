package Ex04;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- KHỞI TẠO HỆ THỐNG ---");
        // 1. Khởi tạo trạm phát (Cảm biến)
        TemperatureSensor sensor = new TemperatureSensor();

        // 2. Khởi tạo các khán giả (Thiết bị)
        Fan smartFan = new Fan();
        Humidifier smartHumidifier = new Humidifier();

        // 3. Đăng ký khán giả vào trạm phát
        sensor.attach(smartFan);
        sensor.attach(smartHumidifier);

        System.out.println("\n--- BẮT ĐẦU MÔ PHỎNG SỰ THAY ĐỔI NHIỆT ĐỘ ---");

        // Kịch bản 1: Trời lạnh
        System.out.println("Set nhiệt độ = 18");
        sensor.setTemperature(18);
        // Các thiết bị sẽ tự động phản ứng mà không cần Main phải gọi Fan.turnOff()

        try { Thread.sleep(2000); } catch (InterruptedException e) {} // Chờ 2 giây cho sinh động

        // Kịch bản 2: Trời bình thường
        System.out.println("\nSet nhiệt độ = 22");
        sensor.setTemperature(22);

        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        // Kịch bản 3: Trời nóng
        System.out.println("\nSet nhiệt độ = 26");
        sensor.setTemperature(26);
    }
}