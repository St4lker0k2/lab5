package CLI.Commands;

import CLI.Command;
import CLI.ConverterCommandLine;
import StoredData.*;

import java.util.Date;
import java.util.List;

/**
 * Класс-команда, реализующий обновление значений для элемента, найденного по введённому пользователем id
 */
public class UdpateCommand extends Command {
    public UdpateCommand() {
        super(List.of(2));
    }

    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        for (LabWork labWork : labWorkArrayDeque.getLabWorks()) {
            try {
                if (labWork.getId() == Integer.parseInt(args[1])) {
                    labWork.setName(args[2]);
                    labWork.setCoordinates(ConverterCommandLine.getCoordinatesFromCL());
                    labWork.setCreationDate(new Date());
                    labWork.setMinimalPoint(ConverterCommandLine.getMinimalPointFromCL());
                    labWork.setDifficulty(ConverterCommandLine.getDifficultyFromCL());
                    labWork.setDiscipline(ConverterCommandLine.getDisciplineFromCL());
                    return "Элемент успешно изменён";
                }
            } catch (NumberFormatException e) {
                return "Вы ввели неправильный формат данных. Воспользуйтесь командой снова";
            }
        }
        return "Элемент найти не удалось";
    }

    @Override
    public String describe() {
        return "";
    }
}
