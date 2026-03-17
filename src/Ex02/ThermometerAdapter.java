package Ex02;

public class ThermometerAdapter implements TemperatureSensor {
    private OldThermometer oldThermometer;

    public ThermometerAdapter(OldThermometer oldThermometer) {
        this.oldThermometer = oldThermometer;
    }

    @Override
    public double getTemperatureCelsius() {
        int fahrenheit = oldThermometer.getTemperatureFahrenheit();
        // Áp dụng công thức: (F - 32) * 5 / 9
        double celsius = (fahrenheit - 32) * 5.0 / 9.0;

        System.out.print("(chuyển đổi từ " + fahrenheit + "°F) ");
        return Math.round(celsius * 10.0) / 10.0; // Làm tròn 1 chữ số thập phân (25.5)
    }
}