package Ex05;
public class ACSetTempCommand implements Command {
    private AirConditioner ac;
    private int temp;
    public ACSetTempCommand(AirConditioner ac, int temp) { this.ac = ac; this.temp = temp; }
    @Override
    public void execute() {
        System.out.print("SleepMode: "); ac.setTemperature(temp);
    }
}