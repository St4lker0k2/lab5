package CLI.Commands;

import CLI.Command;
import CLI.ConverterCommandLine;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс-команда, который реализует добавление нового элемента, если его minimalPoint меньше наименьшего значения minimalPoint в коллекции {@link LabWorkArrayDeque}
 */
public class AddIfMinCommand extends Command {

    public AddIfMinCommand() {
        super(List.of(1));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        try {
            LabWork newLabWork = ConverterCommandLine.getLabworkFromCL(args);
            if (newLabWork.getMinimalPoint() < labWorkArrayDeque.getMinMinimalPoint()) {
                labWorkArrayDeque.addElement(newLabWork);
                return "Элемент успешно добавлен";}

            return "Элемент не был добавлен";
        }catch (NullPointerException e){
            return "В коллекции нет элементов, так что команда будет выполнена некорректно";
        }
    }

    @Override
    public String describe() {
        return "";
    }
}
