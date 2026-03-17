package Ex04;

import java.util.ArrayList;
import java.util.List;

public class TemperatureSensor implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private int temperature;

    @Override
    public void attach(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
        System.out.println("Đã hủy đăng ký một thiết bị.");
    }

    @Override
    public void notifyObservers() {
        // Cầm loa thông báo cho tất cả các thiết bị trong danh sách
        for (Observer o : observers) {
            o.update(temperature);
        }
    }

    // Khi nhiệt độ bị thay đổi, tự động phát thông báo
    public void setTemperature(int temperature) {
        System.out.println("\n[Cảm biến]: Nhiệt độ hiện tại = " + temperature + "°C");
        this.temperature = temperature;
        notifyObservers(); // Kích hoạt phản ứng dây chuyền
    }
}