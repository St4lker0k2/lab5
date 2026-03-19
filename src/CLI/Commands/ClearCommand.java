package CLI.Commands;

import CLI.Command;
import StoredData.LabWorkArrayDeque;

import java.util.List;

/**
 * Класс-команда, реализующий очистку коллекции {@link LabWorkArrayDeque} от содержимого
 */
public class ClearCommand extends Command {
    public ClearCommand() {
        super(List.of(0));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        labWorkArrayDeque.clearCollection();
        return "Коллекция успешно очищена";
    }

    @Override
    public String describe() {
        return "";
    }
}
