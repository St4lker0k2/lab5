package CLI.Commands;

import CLI.Command;
import StoredData.LabWorkArrayDeque;

import java.util.List;

/**
 * Класс-команда, реализующий вывод информации о коллекции{@link LabWorkArrayDeque}: тип хранимых данных, дата инициализации и кол-во элементов, хранящихся в ней
 */
public class InfoCommand extends Command {
    public InfoCommand() {
        super(List.of(0));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        if (!labWorkArrayDeque.getLabWorks().isEmpty()) {
            return "Тип хранимых данных: " + labWorkArrayDeque.getLabWorks().peekFirst().getClass().getSimpleName() + ". Дата инициализации: " + labWorkArrayDeque.getDateInitialization() + ". Количество элементов: " + labWorkArrayDeque.getLabWorks().size();
        } else {
            return "Коллекция пуста. Дата инициализации: " + labWorkArrayDeque.getDateInitialization();
        }
    }

    @Override
    public String describe() {
        return "";
    }
}
