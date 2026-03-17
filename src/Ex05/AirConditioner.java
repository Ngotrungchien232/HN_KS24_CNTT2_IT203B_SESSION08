package Ex05;

public class AirConditioner implements Observer {
    private int temperature = 25;

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Điều hòa: Nhiệt độ = " + this.temperature + "°C");
    }

    @Override
    public void update(int temperature) {
        if (temperature >= 30) {
            System.out.println("   -> [Auto] Điều hòa phát hiện trời nóng, tự động giảm xuống 26°C!");
            setTemperature(26);
        }
    }

    public String getStatus() { return temperature + "°C"; }
}