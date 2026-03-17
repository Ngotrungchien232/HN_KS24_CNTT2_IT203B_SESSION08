package Ex05;
public class FanSetLowCommand implements Command {
    private Fan fan;
    public FanSetLowCommand(Fan fan) { this.fan = fan; }
    @Override
    public void execute() {
        System.out.print("SleepMode: "); fan.setLowSpeed();
    }
}