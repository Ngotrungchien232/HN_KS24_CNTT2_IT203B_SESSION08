package Ex05;
import java.util.List;

public class SleepModeCommand implements Command {
    private List<Command> macroCommands;

    public SleepModeCommand(List<Command> macroCommands) {
        this.macroCommands = macroCommands;
    }

    @Override
    public void execute() {
        System.out.println("\n>>> KÍCH HOẠT CHẾ ĐỘ NGỦ <<<");
        for (Command cmd : macroCommands) {
            cmd.execute();
        }
    }
}