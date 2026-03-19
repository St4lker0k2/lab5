package CLI.Commands;

import CLI.Command;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Класс-команда, реализующий группировку содержимого файла по значению id и вывод длин образовавшихся групп
 */
public class GroupCountingCommand extends Command {
    public GroupCountingCommand() {
        super(List.of(0));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        HashMap<Long, ArrayList<LabWork>> groups = new HashMap<>();
        for (LabWork labWork : labWorkArrayDeque.getLabWorks()) {
            groups.computeIfAbsent(labWork.getId(), k -> new ArrayList<>()).add(labWork);
        }
        for (Map.Entry<Long, ArrayList<LabWork>> entry : groups.entrySet()) {
            System.out.printf("Группа с id %d имеет длину %d\n", entry.getKey(), entry.getValue().size());
        }
        return "Команда выполнена";
    }

    @Override
    public String describe() {
        return "";
    }
}
