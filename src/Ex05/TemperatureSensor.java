package Ex05;
import java.util.ArrayList;
import java.util.List;

public class TemperatureSensor implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private int temperature = 25; // Nhiệt độ mặc định

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(temperature);
        }
    }

    public void setTemperature(int temperature) {
        System.out.println("\n[Cảm biến]: Nhiệt độ môi trường thay đổi thành " + temperature + "°C");
        this.temperature = temperature;
        notifyObservers(); // Tự động báo cho các thiết bị
    }
}