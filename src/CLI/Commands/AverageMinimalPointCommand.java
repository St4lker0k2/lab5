package CLI.Commands;

import CLI.Command;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.List;

/**
 * Класс-команда, которая реализует вывод среднеарифметического значения поля minimalPoint в коллекции {@link LabWorkArrayDeque}
 */
public class AverageMinimalPointCommand extends Command {
    public AverageMinimalPointCommand() {
        super(List.of(0));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        double result = 0;
        for (LabWork labWork : labWorkArrayDeque.getLabWorks()){
            result += labWork.getMinimalPoint();
        }
        return String.format("%s", result/labWorkArrayDeque.getLabWorks().size());

    }

    @Override
    public String describe() {
        return "";
    }
}
