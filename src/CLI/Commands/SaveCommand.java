package CLI.Commands;

import CLI.Command;
import CLI.XMLConverter;
import StoredData.LabWorkArrayDeque;

import java.io.File;
import java.util.List;

/**
 * Класс-команда, реализующий сохранение коллекции {@link LabWorkArrayDeque} в файл, который ранее был прочитан и конвертирован {@link XMLConverter}в коллекцию
 */
public class SaveCommand extends Command {
    private final XMLConverter xmlConverter;
    private final File file;

    /**
     * Конструктор, который позволяет сохранить файл и конвертер в качестве полей данного класса для дальнейшего использования
     * @param xmlConverter Использованный ранее конвертер из и в XML формат
     * @param pathToFile Путь до файла, в который будем сохранять коллекцию
     */
    public SaveCommand(XMLConverter xmlConverter, File pathToFile){
        super(List.of(0));
        this.xmlConverter = xmlConverter;
        this.file = pathToFile;
    }
    @Override
    public String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        xmlConverter.marshallXMLFile(labWorkArrayDeque, file);
        return "Файл успешно сохранён";
    }

    @Override
    public String describe() {
        return "";
    }
}
