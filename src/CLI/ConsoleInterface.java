package CLI;

import java.util.Scanner;

/**
 * Класс, реализующий ввод пользователем команды
 */
public class ConsoleInterface {
    private final Scanner scanner = new Scanner(System.in);
    private final CommandProcessor commandProcessor;

    public ConsoleInterface (CommandProcessor commandProcessor){
        this.commandProcessor = commandProcessor;
    }

    /**
     * Метод, в котором реализуется запрос у пользователя ввода команды и вывод её результата
     */
    public void run() {
        System.out.println("\nВведите команды (воспользуйтесь командой help для вывода списка доступных команд)");
        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();
            if (input.equals("q")){
                break;
            }
            System.out.println(commandProcessor.process(input));
        }
    }
}
