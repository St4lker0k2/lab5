package CLI.Commands;

import CLI.Command;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.List;

/**
 Класс-команда, реализующий вывод содержимого коллекции в строковом представлении{@link LabWork#stringRepresentation()}
 */
public class ShowCommand extends Command {
    public ShowCommand() {
        super(List.of(0));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        if (labWorkArrayDeque.getLabWorks() == null) {
            return "Список пуст";
        }
        for (LabWork labWork : labWorkArrayDeque.getLabWorks()) {
            try {
                System.out.println(labWork.stringRepresentation());
            }catch (NullPointerException e){
                System.out.printf("Элемент с id %s не был выведен, т.к. поле, которое не должно быть null, равно null\n", labWork.getId());
            }
        }
        return "Вывод окончен";
    }

    @Override
    public String describe() {
        return "";
    }
}
