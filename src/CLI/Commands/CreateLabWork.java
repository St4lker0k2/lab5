package CLI.Commands;

import CLI.Command;
import CLI.ConverterCommandLine;
import StoredData.LabWork;
import StoredData.LabWorkArrayDeque;

import java.util.List;

public class CreateLabWork extends Command {
    public CreateLabWork() {
        super(List.of(1));
    }

    @Override
    protected String execute(String[] args, LabWorkArrayDeque labWorkArrayDeque) {
        LabWork labWork = ConverterCommandLine.getLabworkFromCL(args);
        System.out.println(labWork.getId());
        System.out.println(labWork.getName());
        System.out.println(labWork.getCreationDate());
        return "Экземпляр создан";
    }

    @Override
    public String describe() {
        return "";
    }
}
