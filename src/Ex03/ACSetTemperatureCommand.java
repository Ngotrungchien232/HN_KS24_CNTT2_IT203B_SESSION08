package Ex03;

public class ACSetTemperatureCommand implements Command {
    private AirConditioner ac;
    private int newTemp;
    private int oldTemp; // Biến nhớ nhiệt độ cũ

    public ACSetTemperatureCommand(AirConditioner ac, int newTemp) {
        this.ac = ac;
        this.newTemp = newTemp;
    }

    @Override
    public void execute() {
        // Lưu lại nhiệt độ hiện tại trước khi thay đổi
        oldTemp = ac.getTemperature();
        ac.setTemperature(newTemp);
    }

    @Override
    public void undo() {
        System.out.print("Undo (quay lại " + oldTemp + "°C): ");
        ac.setTemperature(oldTemp);
    }
}