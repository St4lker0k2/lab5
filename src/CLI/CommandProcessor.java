package CLI;

import CLI.Commands.*;
import StoredData.LabWorkArrayDeque;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Класс, реализующий отбор команды, введённой пользователем, из списка имеющихся команд и её выполнение
 */
public class CommandProcessor {
    private final LabWorkArrayDeque labWorkArrayDeque;
    /**
     * Словарь, хранящий в себе команды по их названию
     */
    private final Map<String, Command> commands = new HashMap<>();

    public CommandProcessor(XMLConverter xmlConverter, File file, LabWorkArrayDeque labWorkArrayDeque){
        this.labWorkArrayDeque = labWorkArrayDeque;
        commands.put("add", new AddCommand());
        commands.put("add_if_min", new AddIfMinCommand());
        commands.put("average_of_minimal_point", new AverageMinimalPointCommand());
        commands.put("clear", new ClearCommand());
        commands.put("create", new CreateLabWork());
        commands.put("execute_script", new ExecuteScriptCommand(this));
        commands.put("head", new HeadCommand());
        commands.put("exit", new ExitCommand());
        commands.put("group_counting_by_id", new GroupCountingCommand());
        commands.put("info", new InfoCommand());
        commands.put("remove_any_by_minimalPoint", new RemoveByAnyMinimalPointCommand());
        commands.put("remove_by_id", new RemoveByIdCommand());
        commands.put("remove_greater", new RemoveGreaterCommand());
        commands.put("save", new SaveCommand(xmlConverter, file));
        commands.put("update", new UdpateCommand());
        commands.put("show", new ShowCommand());
        commands.put("help", new HelpCommand(commands));
    }

    /**
     * Метод, реализующие распознавание команды, введённой пользователем, и её исполнение
     * @param input Пользовательский ввод
     * @return Возвращает результат успешного выполнения команды или возникшую ошибку
     */
    public String process(String input){
        String[] parts = input.split("\\s+");
        Command command = commands.get(parts[0]);
        if (command != null){
            if (command.getListOfAvailableParameters.contains(parts.length - 1)) {
                try {
                    return command.execute(parts, labWorkArrayDeque);
                } catch (ArrayIndexOutOfBoundsException e) {
                    return "Вы неверно ввели команду. Воспользуйтесь командой help";}
            }else {
                return "Команда принимает следующее кол-во параметров: "+command.getListOfAvailableParameters.stream().map(String::valueOf).collect(Collectors.joining(", "));}
        }else{
            return ("Неизвестная команда");}
    }
}
