package CLI.Commands;

import CLI.Command;
import StoredData.LabWorkArrayDeque;

import java.util.List;
import java.util.Map;

/**
 * Класс-команда, реализующий вывод доступных пользователю команд и вывод описания команды, введённой пользователем после команды help в той же строке
 */
public class HelpCommand extends Command {
    private final Map<String, Command> commandMemory;
    public HelpCommand(Map<String, Command> commands) {
        super(List.of(0, 1));
        this.commandMemory = commands;
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        StringBuilder text = new StringBuilder();
        if (args.length == 1){
            text.append("Список доступных команд:\n");
            for (Map.Entry<String, Command> entry : commandMemory.entrySet()){
                text.append(String.format("%s: %s\n", entry.getKey(), entry.getValue().describe()));
            }
            return text.toString();
        }
        if (args.length == 2){
            if (commandMemory.get(args[1]) == null){
                return errorName();
            }
            text.append(commandMemory.get(args[1]).describe());
        }else {
            text.append(errorName());
        }
        return text.toString();
    }

    @Override
    public String describe() {
        return "Вид команды: help <название команды>\nОписание: выведет описание введённой команды";
    }
}
