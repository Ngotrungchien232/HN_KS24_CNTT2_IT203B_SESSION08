package Ex03;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class RemoteControl {
    // Lưu danh sách các nút bấm (VD: Nút 1 -> Lệnh Bật Đèn)
    private Map<Integer, Command> buttons = new HashMap<>();

    // Ngăn xếp lưu lịch sử lệnh để Undo
    private Stack<Command> history = new Stack<>();

    // Gán lệnh vào một nút bất kỳ
    public void setCommand(int slot, Command command) {
        buttons.put(slot, command);
        System.out.println("Đã gán lệnh cho nút " + slot);
    }

    // Nhấn nút
    public void pressButton(int slot) {
        Command command = buttons.get(slot);
        if (command != null) {
            command.execute();
            history.push(command); // Đẩy lệnh vừa chạy vào lịch sử
        } else {
            System.out.println("Nút " + slot + " chưa được gán lệnh!");
        }
    }

    // Nút Undo vạn năng
    public void pressUndo() {
        if (!history.isEmpty()) {
            Command lastCommand = history.pop(); // Lấy lệnh gần nhất ra
            lastCommand.undo(); // Bắt nó đảo ngược trạng thái
        } else {
            System.out.println("Không có thao tác nào để Undo!");
        }
    }
}