package CLI.Commands;

import CLI.Command;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.List;

/**
 * Класс-команда, реализующий удаление одного экземпляра {@link LabWork} из коллекции {@link LabWorkArrayDeque} по его id
 */
public class RemoveByIdCommand extends Command {
    public RemoveByIdCommand() {
        super(List.of(1));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        for (LabWork labWork : labWorkArrayDeque.getLabWorks()){
            if (args[1].equals(Long.toString(labWork.getId()))){
                LabWorkArrayDeque.getFreeIds().remove(labWork.getId());
                labWorkArrayDeque.removeElement(labWork);
                return "Элемент успешно удалён";}
        }
        return "Элемент не найден";
    }

    @Override
    public String describe() {
        return "";
    }
}
