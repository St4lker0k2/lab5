package CLI.Commands;

import CLI.Command;
import CLI.CommandProcessor;
import CLI.ConverterCommandLine;
import StoredData.LabWorkArrayDeque;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Класс-команда, реализующий выполнение команд в указанном файле
 */
public class ExecuteScriptCommand extends Command {
    private final CommandProcessor commandProcessor;
    public ExecuteScriptCommand(CommandProcessor commandProcessor){
        super(List.of(1));
        this.commandProcessor = commandProcessor;}

    /**
     * Метод, реализующий выполнение скрипта из указанного файла
     * @param args Пользовательский ввод: "название_команды название_файла"
     * @param labWorkArrayDeque Коллекция, с которой взаимодействует пользователь
     * @return Результат выполнения данной команды
     */
    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        try {
            File file = new File("C:\\Users\\prost\\OneDrive\\Рабочий стол\\Папка для Java\\lab 5.0\\src\\" + args[1]);
            Scanner scanner = new Scanner(file);
            String command;
            while (scanner.hasNext()) {
                ConverterCommandLine.setScanner(scanner);
                if (!(command = scanner.nextLine()).contains("execute_script")) {
                    System.out.println(commandProcessor.process(command));
                }else {
                    System.out.println("Была считана, но не выполнена команда execute_script");
                }
            }
            ConverterCommandLine.setScanner(new Scanner(System.in));
        } catch (IOException e) {
            return "Файл с таким названием не найден или недоступен для использования";
        }
        return "Скрипт выполнен";

    }

    @Override
    public String describe() {
        return "";
    }
}
