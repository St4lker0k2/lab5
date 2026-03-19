package StoredData;
import javax.xml.bind.annotation.XmlType;
import java.util.Scanner;
/**
 * Класс, который является одним из полей класс LabWork {@link LabWork}
 */
@XmlType(propOrder = {"name", "selfStudyHours"})
public class Discipline {
    /**
     * Шаблон для вывода строкового представления экземпляра класса Coordinates
     */
    private final static String tamplateForStringPresentation = "{name=%s, selfStudyHours=%d}";
    private String name;
    private Long selfStudyHours;

    public Discipline(){}

    /**
     * Конструктор для класса Discipline, который реализует создания экземпляра через пользовательский ввод
     * @param scanner Экземпляр Scanner, который читает ввод в консоль
     */

    /**
     * Метод, возвращающий строковой представления экземпляра класса Coordinates
     * @return Выводит строку по шаблону{@link Discipline#tamplateForStringPresentation}
     */
    public String stringPresentation(){
        return String.format(tamplateForStringPresentation, this.name, this.selfStudyHours);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getSelfStudyHours() {
        return selfStudyHours;
    }

    public void setSelfStudyHours(Long selfStudyHours) {
        this.selfStudyHours = selfStudyHours;
    }
}
