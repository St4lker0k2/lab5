package StoredData;

import javax.xml.bind.annotation.XmlType;
import java.util.Scanner;

/**
 * Класс, который является одним из полей класс LabWork {@link LabWork}
 */
@XmlType(propOrder = {"x", "y"}, name = "coordinatessss")
public class Coordinates {
    /**
     * Шаблон для вывода строкового представления экземпляра класса Coordinates
     */
    private final static String tamplateForStringPresentation = "{x=%d, y=%d}";
    private int x;
    private Long y;

    public Coordinates(){}

    /**
     * Конструктор для класса Coordinates, который реализует создания экземпляра через пользовательский ввод
     * @param scanner Экземпляр Scanner, который читает ввод в консоль
     */


    /**
     * Метод, возвращающий строковой представления экземпляра класса Coordinates
     * @return Выводит строку по шаблону{@link Coordinates#tamplateForStringPresentation}
     */
    public String stringPresentation(){
        return String.format(tamplateForStringPresentation, this.x, this.y);
    }

    public static boolean validateY(Long y){
        return y != null && y > -379;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public Long getY() {
        return y;
    }

    public void setY(Long y) {
        this.y = y;
    }
}
