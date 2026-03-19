package StoredData;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.PriorityQueue;

/**
 * Класс "обёртки", который должен хранить в себе коллекцию и реализовывать недоступные для ArrayDequeue методы
 */
@XmlRootElement
public class LabWorkArrayDeque {
    private Date dateInitialization;
    private ArrayDeque<LabWork> labWorks;
    private static final PriorityQueue<Long> freeIds = new PriorityQueue<>();

    public LabWorkArrayDeque(){}

    public LabWorkArrayDeque(ArrayDeque<LabWork> labWorks){
        this.labWorks = labWorks;
        this.dateInitialization = new Date();
    }

    public void addElement(LabWork labWork){
        long id = 1L;
        labWork.setId(id);
        while (true) {
            if (LabWorkArrayDeque.getFreeIds().contains(labWork.getId())) {
                labWork.setId(labWork.getId()+1);
            } else {
                LabWorkArrayDeque.getFreeIds().add(labWork.getId());
                labWorks.add(labWork);
                break;
            }
        }
    }

    public void removeElement(LabWork labWork){
        freeIds.remove(labWork.getId());
        this.labWorks.remove(labWork);
    }

    public void clearCollection(){
        this.labWorks.clear();
    }

    public LabWork peekFirstElement(){
        return this.labWorks.peekFirst();
    }
    @XmlElement(name = "labWork")
    public ArrayDeque<LabWork> getLabWorks() {
        return labWorks;
    }

    public void setLabWorks(ArrayDeque<LabWork> labWorks) {
        this.labWorks = labWorks;
    }

    public Date getDateInitialization() {
        return dateInitialization;
    }

    public static PriorityQueue<Long> getFreeIds(){
        return freeIds;
    }

    public double getMinMinimalPoint() throws NullPointerException{
        double minMinimalPoint = labWorks.peek().getMinimalPoint();
        for (LabWork labWork : this.labWorks){
            if (minMinimalPoint > labWork.getId()){
                minMinimalPoint = labWork.getId();
            }
        }
        return minMinimalPoint;
    }

    public void setDateInitialization(Date dateInitialization){
        this.dateInitialization = dateInitialization;
    }
}
