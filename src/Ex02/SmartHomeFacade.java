package Ex02;

public class SmartHomeFacade {
    private Light light;
    private Fan fan;
    private AirConditioner ac;
    private TemperatureSensor tempSensor;

    // Quản gia nhận việc quản lý toàn bộ thiết bị và cảm biến
    public SmartHomeFacade(Light light, Fan fan, AirConditioner ac, TemperatureSensor tempSensor) {
        this.light = light;
        this.fan = fan;
        this.ac = ac;
        this.tempSensor = tempSensor;
    }

    // Nút "Rời nhà" (Gom 3 thao tác làm 1)
    public void leaveHome() {
        light.turnOff();
        fan.turnOff();
        ac.turnOff();
    }

    // Nút "Đi ngủ" (Gom 3 thao tác làm 1)
    public void sleepMode() {
        light.turnOff();
        ac.setTemperature(28);
        fan.setLowSpeed();
    }

    // Nút "Xem nhiệt độ" (Dùng Adapter ngầm bên trong)
    public void printCurrentTemperature() {
        double tempC = tempSensor.getTemperatureCelsius();
        System.out.println("Nhiệt độ hiện tại: " + tempC + "°C");
    }
}