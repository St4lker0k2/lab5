package CLI.Commands;

import CLI.Command;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.List;

/**
 * Класс-команда, реализующий удаления элемента, значение minimalPoint которого соответствует значению, введённому пользователем
 */
public class RemoveByAnyMinimalPointCommand extends Command {
    public RemoveByAnyMinimalPointCommand() {
        super(List.of(1));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        try {
            double minimalPoint = Double.parseDouble(args[1]);
            for (LabWork labWork : labWorkArrayDeque.getLabWorks()){
                if (labWork.getMinimalPoint() == minimalPoint){
                    labWorkArrayDeque.removeElement(labWork);
                    return "Первый попавшийся элемент был удалён";}
            }
            return "Элемент с таким minimalPoint не найден";
        }catch (NumberFormatException e){
            return "Неподходящий формат значения. Попробуйте заново";}
    }

    @Override
    public String describe() {
        return "";
    }
}
