package CLI;

import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import java.io.File;
import java.util.Date;

/**
 * Класс, который реализует десериализацию (marshalling) и сериализацию (unmarshalling)
 */
public class XMLConverter {
    /**
     * Метод для конвертации коллекции в формат XML и запись в файл
     * @param labWorks Коллекция типа {@link LabWorkArrayDeque}
     * @param file Файл, в который необходимо записать конвертированную коллекцию
     */
    public void marshallXMLFile(LabWorkArrayDeque labWorks, File file){
        try {
            JAXBContext context = JAXBContext.newInstance(LabWorkArrayDeque.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            marshaller.marshal(labWorks, file);
        } catch (JAXBException e) {
            System.out.println("Возникла ошибка конвертации XML в бинарный объект. Проверьте поля и их геттеры и сеттеры");}
    }

    /**
     * Метод конвертации содержимого файла в формате XML в бинарный объект - коллекцию
     * @param file Файл, из которого нужно прочитать коллекцию в формате XML
     * @return Коллекция типа {@link LabWorkArrayDeque}, считанная из указанного файла
     */
    public LabWorkArrayDeque unmarshallXMLFile(File file){
        try {
            JAXBContext context = JAXBContext.newInstance(LabWorkArrayDeque.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            LabWorkArrayDeque labWorkArrayDeque = (LabWorkArrayDeque) unmarshaller.unmarshal(file);
            labWorkArrayDeque.setDateInitialization(new Date());
            for (LabWork labWork : labWorkArrayDeque.getLabWorks()){
                if (LabWorkArrayDeque.getFreeIds().contains(labWork.getId())){
                    System.out.printf("Лабораторная с id %d уже существует. " +
                            "Исправьте данные в файле, иначе он не будет записан в коллекцию", labWork.getId());
                    labWorkArrayDeque.getLabWorks().remove(labWork);
                }else {
                    LabWorkArrayDeque.getFreeIds().add(labWork.getId());
                }
            }
            return labWorkArrayDeque;
        } catch (JAXBException e) {
            System.out.println("Возникла ошибка конвертации XML в бинарный объект. Проверьте поля и их геттеры и сеттеры");
            return null;
        }
    }
}
