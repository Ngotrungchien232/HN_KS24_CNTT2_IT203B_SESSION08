package Ex05;

public class LightOffCommand implements Command {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    @Override
    public void execute() {
        System.out.print("SleepMode: "); light.turnOff();
    }
}