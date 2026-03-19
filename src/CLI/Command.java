package CLI;
import StoredData.LabWorkArrayDeque;

import java.util.ArrayList;
import java.util.List;

/**
 * Интерфейс, который определяет методы для всех команд, доступных пользователю
 */
public abstract class Command {
    protected List<Integer> getListOfAvailableParameters;

    protected Command(List<Integer> maxCountParameters) {
        this.getListOfAvailableParameters = maxCountParameters;
    }

    protected abstract String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque);
    /**
     * Описание команды
     * @return Строковое описание команды
     */
    public abstract String describe();


    public List<Integer> getMaxCountParameters() {
        return this.getListOfAvailableParameters;
    }

    protected String errorName(){return "Нераспознана команда: неправильно введено название команды | команда отсутствует\nВоспользуйтесь командой help";}
}