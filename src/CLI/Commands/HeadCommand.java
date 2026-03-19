package CLI.Commands;

import CLI.Command;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.List;

/**
 * Класс-команда, реализующий вывод первого элемента коллекции
 */
public class HeadCommand extends Command {
    public HeadCommand() {
        super(List.of(0));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        LabWork labWork = labWorkArrayDeque.peekFirstElement();
        if (labWork != null) {
            return labWork.stringRepresentation();
        }
        return "Первый элемент отсутствует (коллекция пуста)";
    }

    @Override
    public String describe() {
        return "";
    }
}
