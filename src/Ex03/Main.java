package Ex03;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo các thiết bị thực tế (Receivers)
        Light livingRoomLight = new Light();
        AirConditioner bedroomAC = new AirConditioner(); // Đang ở 25 độ

        // 2. Khởi tạo cái Điều khiển (Invoker)
        RemoteControl remote = new RemoteControl();

        System.out.println("--- THIẾT LẬP REMOTE ---");
        System.out.println("Gán nút 1: Bật đèn");
        remote.setCommand(1, new LightOnCommand(livingRoomLight));

        System.out.println("Gán nút 2: Tắt đèn");
        remote.setCommand(2, new LightOffCommand(livingRoomLight));

        System.out.println("Gán nút 3: Set điều hòa 26°C");
        remote.setCommand(3, new ACSetTemperatureCommand(bedroomAC, 26));

        System.out.println("\n--- SỬ DỤNG REMOTE ---");

        System.out.println("\n[Nhấn nút 1]");
        remote.pressButton(1);

        System.out.println("\n[Nhấn nút 2]");
        remote.pressButton(2);

        System.out.println("\n[Nhấn Undo]");
        remote.pressUndo(); // Kỳ vọng: Tắt đèn -> Bật đèn

        System.out.println("\n[Nhấn nút 3]");
        remote.pressButton(3); // Cài AC lên 26

        System.out.println("\n[Nhấn Undo]");
        remote.pressUndo(); // Kỳ vọng: Đưa AC về lại 25
    }
}