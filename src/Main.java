import CLI.CommandProcessor;
import CLI.ConsoleInterface;
import CLI.XMLConverter;
import StoredData.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Scanner;
/**
 * Класс, в котором запускается и выполняется работа всей программы
 */public class Main {
    /**
     * Здесь выполняется поиск файла, сериализация его содержимого из файла типа XML и выполнение пользовательских команд
     * */
    public static void main(String[] args) {

        XMLConverter xmlConverter = new XMLConverter();
        File myFile = findFile("C:\\Users\\prost\\OneDrive\\Рабочий стол\\Папка для Java\\lab 5.0\\src\\");
        LabWorkArrayDeque labWorkArrayDeque = xmlConverter.unmarshallXMLFile(myFile);
        CommandProcessor commandProcessor = new CommandProcessor(xmlConverter, myFile, labWorkArrayDeque);
        ConsoleInterface consoleInterface = new ConsoleInterface(commandProcessor);
        consoleInterface.run();
    }

    /**
     * Метод, предназначенный для поиска файла по введённому пользователем имени в папке, которая поступает в качестве параметра
     * @param pathToDirectory ПуТь до папки, в которой будет осуществляться поиск
     * @return Возвращает найденный файл
     */
    private static File findFile(String pathToDirectory){
        Scanner scanner = new Scanner(System.in);



        while (true) {
            System.out.print("Введите имя файла: ");
            String fileName = scanner.nextLine();

            File file = new File(pathToDirectory, fileName);

            try {
                if (!file.exists()) {
                    System.out.println("Файл не найден.");
                    continue;}

                if (!file.isFile()) {
                    System.out.println("Это не файл.");
                    continue;}

                Files.newInputStream(file.toPath()).close();
                System.out.println("Файл найден: " + file.getAbsolutePath());
                return file;

            } catch (IOException e) {
                System.out.println("Нет доступа к файлу или ошибка ввода-вывода.");
            }
        }
    }
}