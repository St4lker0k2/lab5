package CLI.Commands;

import CLI.Command;
import CLI.ConverterCommandLine;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс-команда, реализующий добавление в коллекцию нового элемента типа LabWork {@link LabWork}
 */
public class AddCommand extends Command {

    public AddCommand() {
        super(List.of(1));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        labWorkArrayDeque.addElement(ConverterCommandLine.getLabworkFromCL(args));
        return "Элемент успешно добавлен в коллекцию";
    }

    @Override
    public String describe() {
        return "Команда добавляет в коллекцию новый элемент\nВид команды: add name_lab_work";
    }
}
