package view;
import controller.Controller;
import exception.MyException;
import model.adt.MyDictionary;
import model.adt.MyIDictionary;
import model.statements.IStmt;
import model.types.IType;


public class RunExample extends Command {
    private final Controller ctrl;
    private final IStmt program;

    public RunExample(String key, String desc, IStmt program, Controller ctrl) {
        super(key, desc);
        this.program = program;
        this.ctrl = ctrl;
    }

    @Override
    public void execute() {
        try {
            MyIDictionary<String, IType> typeEnv = new MyDictionary<>();
            program.typecheck(typeEnv);
            ctrl.allStepA5();
        } catch (MyException e) {
            System.out.println("Typecheck error: " + e.getMessage());
        }
    }
}
