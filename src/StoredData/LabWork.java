package StoredData;

import CLI.ConverterCommandLine;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.Date;
import java.util.PriorityQueue;

/**
 * Основной класс, который будет храниться в коллекции типа ArrayDequeue.
 */

@XmlType(propOrder = {"id", "name", "coordinates", "creationDate", "minimalPoint", "difficulty", "discipline"})
@XmlRootElement
public class LabWork implements Comparable<LabWork>{
    /**
     * Шаблон для вывода строкового представления экземпляра класса LabWork
     */
    private final static String templateForStringRepresentation = "{id=%d, name=%s, coordinates%s, creationDate=%s, minimalPoint=%f, difficulty=%s, discipline=%s}";
    private static long nextId = 1;
    /**
     * Поле, которое хранит в себе список недоступных для использования id
     */
    private long id;
    private double minimalPoint;
    private String name;
    private Coordinates coordinates;
    private java.util.Date creationDate;
    private Difficulty difficulty;
    private Discipline discipline;

    public LabWork(){}

    /**
     * Метод, возвращающий строковой представления экземпляра класса LabWork
     * @return Выводит строку по шаблону{@link LabWork#templateForStringRepresentation}
     */
    public String stringRepresentation(){
        return String.format(templateForStringRepresentation, this.id, this.name, this.coordinates.stringPresentation(), this.creationDate, this.minimalPoint, this.difficulty.toString(), this.discipline.stringPresentation());
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()){
            throw new RuntimeException();}
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
        nextId++;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    public void setCreationDate(Date creationDate){
        this.creationDate = creationDate;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public void setDiscipline(Discipline discipline) {
        this.discipline = discipline;
    }

    @Override
    public int compareTo(LabWork o) {
        return Math.toIntExact(this.id - o.id);
    }

    public double getMinimalPoint() {
        return minimalPoint;
    }

    public void setMinimalPoint(double minimalPoint) {
        this.minimalPoint = minimalPoint;
    }
}
