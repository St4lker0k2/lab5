package CLI.Commands;

import CLI.Command;
import StoredData.LabWorkArrayDeque;

import java.util.List;

/**
 * Класс-команда, реализующий выход из программы
 */
public class ExitCommand extends Command {
    public ExitCommand() {
        super(List.of(0));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        System.exit(0);
        return "";
    }

    @Override
    public String describe() {
        return "";
    }
}
