package CLI.Commands;

import CLI.Command;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.List;

/**
 * Класс-команда, реализующий удаление одного экземпляра {@link LabWork} из коллекции {@link LabWorkArrayDeque} по следующему критерию:
 * если id, введённое пользователем, меньше элемента, он удаляется из коллекции. Осуществляется обход всех элементов коллекции
 */
public class RemoveGreaterCommand extends Command {
    public RemoveGreaterCommand() {
        super(List.of(1));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque)    {
        for (LabWork labWork : labWorkArrayDeque.getLabWorks()){
            try {
                if (Long.parseLong(args[1]) < labWork.getId()){
                    LabWorkArrayDeque.getFreeIds().remove(labWork.getId());
                    labWorkArrayDeque.removeElement(labWork);}
            }catch (NumberFormatException e){
                System.out.println("Вы ввели неверный формат. Попробуйте ещё раз");
            }
        }
        return "Все элементы, превышающие заданный, удалены";
    }

    @Override
    public String describe() {
        return "";
    }
}
