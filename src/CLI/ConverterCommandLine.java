package CLI;
import StoredData.*;

import java.util.Date;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class ConverterCommandLine {
    private final static String templateForError = "Вы ввели некорректное значения для поля:";
    private static Scanner scanner = new Scanner(System.in);

    public static double getMinimalPointFromCL() throws NoSuchElementException{
        System.out.println("Введите значения для minimalPoint (double)");
        while (true) {
            try {
                double minimalPoint = Double.parseDouble(scanner.nextLine());
                if (minimalPoint <= 0) {
                    System.out.println("Значение этого поля должно быть больше нуля");
                } else {
                    return minimalPoint;
                }
            } catch (NumberFormatException e) {
                System.out.println("Значение не соответствует типу данных double. Попробуйте ещё раз");
            }
        }
    }

    public static void setScanner(Scanner newScanner){
        scanner = newScanner;
    }

    public static LabWork getLabworkFromCL(String[] args){
        LabWork labWork = new LabWork();
        try {
            labWork.setName(args[1]);
            labWork.setCoordinates(getCoordinatesFromCL());
            labWork.setCreationDate(new Date());
            labWork.setMinimalPoint(getMinimalPointFromCL());
            labWork.setDifficulty(getDifficultyFromCL());
            labWork.setDiscipline(getDisciplineFromCL());
            return labWork;
        }catch (NoSuchElementException e){
            System.out.println("Ошибка: у созданного экземпляра некоторые поля null, т.к. не для всех полей нашлось и подошло значение");
            return labWork;
        }
    }

    public static Discipline getDisciplineFromCL() throws NoSuchElementException {
        Discipline discipline = new Discipline();
        System.out.println("Введите значения для полей name (String) и selfStudyHours (Long или null");
        while (true) {
            String input = scanner.nextLine();
            if (input == null || input.trim().isEmpty()){
                System.out.println("Ошибка: строка пуста. Попробуйте снова");
                continue;
            }
            String[] parts = input.split("\\s+");
            if (parts.length == 1) {
                discipline.setName(parts[0]);
                return discipline;
            } else if(parts.length != 2){
                System.out.println("Ошибка: нужно ввести два значения для name и ssh ИЛИ одно для name");
            }else {
                try {
                    discipline.setName(parts[0]);
                    discipline.setSelfStudyHours(Long.parseLong(parts[1]));
                    return discipline;
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: ввод должен содержать строку и целое число");
                }
            }
        }
    }

    /**
     * Метод, реализующий пользовательский ввод значения для поля типа перечисление: вывод доступных значений, проверка на наличие в списке констант и запрос повторной попытки в случае ошибки
     * @return Возвращает верно введённое пользователем значение
     */
    public static Difficulty getDifficultyFromCL() throws NoSuchElementException{
        System.out.println("Теперь необходимо ввести значение для поля Difficulty");
        while (true) {
            System.out.println("Доступные значения:");
            for (Difficulty difficulty1 : Difficulty.values()) {
                System.out.println(difficulty1);
            }
            try {
                return Difficulty.valueOf(scanner.nextLine());
            } catch (IllegalArgumentException e) {
                System.out.printf("%s Difficulty. Попробуйте ещё раз\n", templateForError);
            }
        }
    }

    public static Coordinates getCoordinatesFromCL() throws NoSuchElementException{
        while (true){
            Coordinates coordinates = new Coordinates();
            System.out.println("Введите значения для x (int) и y (Long)");
            String input = scanner.nextLine();
            if (input == null || input.trim().isEmpty()){
                System.out.println("Ошибка: строка пуста. Попробуйте снова");
                continue;
            }
            String[] parts = input.split("\\s+");
            if (parts.length != 2){
                System.out.println("Ошибка: нужно ввести ровно два числа");
                continue;
            }
            try {
                coordinates.setX(Integer.parseInt(parts[0]));
                if (!Coordinates.validateY(Long.parseLong(parts[1]))){
                    System.out.println("Ошибка: y должен быть больше -379");
                    continue;
                }
                coordinates.setY(Long.parseLong(parts[1]));
                return coordinates;
            }catch (NumberFormatException e){
                System.out.println("Ошибка: ввод должен содержать целые числа");
            }
        }
    }
}
