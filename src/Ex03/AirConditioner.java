package Ex03;

public class AirConditioner {
    private int temperature = 25; // Nhiệt độ mặc định ban đầu

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Điều hòa: Nhiệt độ = " + this.temperature);
    }

    public int getTemperature() {
        return temperature;
    }
}