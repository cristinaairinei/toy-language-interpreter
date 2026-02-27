package view;

import controller.Controller;
import exception.MyException;
import model.PrgState;
import model.adt.*;
import model.expressions.*;
import model.statements.*;
import model.types.*;
import model.values.*;
import repository.IRepository;
import repository.Repository;

public class Interpreter {

    public static void main(String[] args) {
        IStmt ex1 =
                new CompStmt(
                        new VarDeclStmt("v", new IntType()),
                        new CompStmt(
                                new AssignStmt("v", new ValueExpression(new IntValue(2))),
                                new PrintStmt(new VariableExpression("v"))
                        )
                );

        IStmt ex2 =
                new CompStmt(
                        new VarDeclStmt("a", new IntType()),
                        new CompStmt(
                                new AssignStmt(
                                        "a",
                                        new ArithExp(
                                                '+',
                                                new ValueExpression(new IntValue(2)),
                                                new ArithExp(
                                                        '*',
                                                        new ValueExpression(new IntValue(3)),
                                                        new ValueExpression(new IntValue(5))
                                                )
                                        )
                                ),
                                new PrintStmt(new VariableExpression("a"))
                        )
                );

        IStmt ex3 =
                new CompStmt(
                        new VarDeclStmt("a", new BoolType()),
                        new CompStmt(
                                new VarDeclStmt("v", new IntType()),
                                new CompStmt(
                                        new AssignStmt("a", new ValueExpression(new BoolValue(true))),
                                        new CompStmt(
                                                new IfStmt(
                                                        new VariableExpression("a"),
                                                        new AssignStmt("v", new ValueExpression(new IntValue(2))),
                                                        new AssignStmt("v", new ValueExpression(new IntValue(3)))
                                                ),
                                                new PrintStmt(new VariableExpression("v"))
                                        )
                                )
                        )
                );

        IStmt ex4 =
                new CompStmt(
                        new VarDeclStmt("v", new RefType(new IntType())),
                        new CompStmt(
                                new NewStmt("v", new ValueExpression(new IntValue(20))),
                                new CompStmt(
                                        new PrintStmt(new ReadHeapExp(new VariableExpression("v"))),
                                        new WriteHeapStmt("v", new ValueExpression(new IntValue(30)))
                                )
                        )
                );

        IStmt ex5 =
                new CompStmt(
                        new VarDeclStmt("v", new IntType()),
                        new CompStmt(
                                new AssignStmt("v", new ValueExpression(new IntValue(4))),
                                new WhileStmt(
                                        new RelationalExpression(
                                                new VariableExpression("v"),
                                                new ValueExpression(new IntValue(0)),
                                                ">"
                                        ),
                                        new CompStmt(
                                                new PrintStmt(new VariableExpression("v")),
                                                new AssignStmt(
                                                        "v",
                                                        new ArithExp(
                                                                '-',
                                                                new VariableExpression("v"),
                                                                new ValueExpression(new IntValue(1))
                                                        )
                                                )
                                        )
                                )
                        )
                );

        IStmt ex6 =
                new CompStmt(
                        new VarDeclStmt("v", new IntType()),
                        new CompStmt(
                                new AssignStmt("v", new ValueExpression(new IntValue(10))),
                                new CompStmt(
                                        new ForkStmt(
                                                new CompStmt(
                                                        new AssignStmt("v", new ValueExpression(new IntValue(32))),
                                                        new PrintStmt(new VariableExpression("v"))
                                                )
                                        ),
                                        new PrintStmt(new VariableExpression("v"))
                                )
                        )
                );

        IStmt ex7 =
                new CompStmt(
                        new VarDeclStmt("v1", new RefType(new IntType())),
                        new CompStmt(
                                new VarDeclStmt("x", new IntType()),
                                new CompStmt(
                                        new NewStmt("v1", new ValueExpression(new IntValue(20))),
                                        new CompStmt(
                                                new NewLockStmt("x"),
                                                new CompStmt(
                                                        new ForkStmt(
                                                                new CompStmt(
                                                                        new LockStmt("x"),
                                                                        new CompStmt(
                                                                                new WriteHeapStmt(
                                                                                        "v1",
                                                                                        new ArithExp(
                                                                                                '-',
                                                                                                new ReadHeapExp(new VariableExpression("v1")),
                                                                                                new ValueExpression(new IntValue(1))
                                                                                        )
                                                                                ),
                                                                                new UnlockStmt("x")
                                                                        )
                                                                )
                                                        ),
                                                        new CompStmt(
                                                                new LockStmt("x"),
                                                                new CompStmt(
                                                                        new PrintStmt(new ReadHeapExp(new VariableExpression("v1"))),
                                                                        new UnlockStmt("x")
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                );
        IStmt exLock =
                new CompStmt(
                        new VarDeclStmt("v1", new RefType(new IntType())),
                        new CompStmt(
                                new VarDeclStmt("v2", new RefType(new IntType())),
                                new CompStmt(
                                        new VarDeclStmt("x", new IntType()),
                                        new CompStmt(
                                                new VarDeclStmt("q", new IntType()),
                                                new CompStmt(
                                                        new NewStmt("v1", new ValueExpression(new IntValue(20))),
                                                        new CompStmt(
                                                                new NewStmt("v2", new ValueExpression(new IntValue(30))),
                                                                new CompStmt(
                                                                        new NewLockStmt("x"),
                                                                        new CompStmt(
                                                                                new ForkStmt(
                                                                                        new CompStmt(
                                                                                                new ForkStmt(
                                                                                                        new CompStmt(
                                                                                                                new LockStmt("x"),
                                                                                                                new CompStmt(
                                                                                                                        new WriteHeapStmt(
                                                                                                                                "v1",
                                                                                                                                new ArithExp('-',
                                                                                                                                        new ReadHeapExp(new VariableExpression("v1")),
                                                                                                                                        new ValueExpression(new IntValue(1))
                                                                                                                                )
                                                                                                                        ),
                                                                                                                        new UnlockStmt("x")
                                                                                                                )
                                                                                                        )
                                                                                                ),
                                                                                                new CompStmt(
                                                                                                        new LockStmt("x"),
                                                                                                        new CompStmt(
                                                                                                                new WriteHeapStmt(
                                                                                                                        "v1",
                                                                                                                        new ArithExp('*',
                                                                                                                                new ReadHeapExp(new VariableExpression("v1")),
                                                                                                                                new ValueExpression(new IntValue(10))
                                                                                                                        )
                                                                                                                ),
                                                                                                                new UnlockStmt("x")
                                                                                                        )
                                                                                                )
                                                                                        )
                                                                                ),
                                                                                new CompStmt(
                                                                                        new NewLockStmt("q"),
                                                                                        new CompStmt(
                                                                                                new ForkStmt(
                                                                                                        new CompStmt(
                                                                                                                new ForkStmt(
                                                                                                                        new CompStmt(
                                                                                                                                new LockStmt("q"),
                                                                                                                                new CompStmt(
                                                                                                                                        new WriteHeapStmt(
                                                                                                                                                "v2",
                                                                                                                                                new ArithExp('+',
                                                                                                                                                        new ReadHeapExp(new VariableExpression("v2")),
                                                                                                                                                        new ValueExpression(new IntValue(5))
                                                                                                                                                )
                                                                                                                                        ),
                                                                                                                                        new UnlockStmt("q")
                                                                                                                                )
                                                                                                                        )
                                                                                                                ),
                                                                                                                new CompStmt(
                                                                                                                        new LockStmt("q"),
                                                                                                                        new CompStmt(
                                                                                                                                new WriteHeapStmt(
                                                                                                                                        "v2",
                                                                                                                                        new ArithExp('*',
                                                                                                                                                new ReadHeapExp(new VariableExpression("v2")),
                                                                                                                                                new ValueExpression(new IntValue(10))
                                                                                                                                        )
                                                                                                                                ),
                                                                                                                                new UnlockStmt("q")
                                                                                                                        )
                                                                                                                )
                                                                                                        )
                                                                                                ),
                                                                                                new CompStmt(
                                                                                                        new NopStmt(),
                                                                                                        new CompStmt(
                                                                                                                new NopStmt(),
                                                                                                                new CompStmt(
                                                                                                                        new LockStmt("x"),
                                                                                                                        new CompStmt(
                                                                                                                                new PrintStmt(new ReadHeapExp(new VariableExpression("v1"))),
                                                                                                                                new CompStmt(
                                                                                                                                        new UnlockStmt("x"),
                                                                                                                                        new CompStmt(
                                                                                                                                                new LockStmt("q"),
                                                                                                                                                new CompStmt(
                                                                                                                                                        new PrintStmt(new ReadHeapExp(new VariableExpression("v2"))),
                                                                                                                                                        new UnlockStmt("q")
                                                                                                                                                )
                                                                                                                                        )
                                                                                                                                )
                                                                                                                        )
                                                                                                                )
                                                                                                        )
                                                                                                )
                                                                                        )
                                                                                )
                                                                        )
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                );

        runExample(exLock, "log_lock.txt");
    }

    private static void runExample(IStmt stmt, String logFile) {

        PrgState prg = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyFileTable(),
                new MyHeap(),
                new MyLockTable(),
                stmt
        );

        IRepository repo = new Repository(logFile);
        repo.addPrg(prg);

        Controller ctrl = new Controller(repo);
        try {
            ctrl.allStepA5();
        } catch (MyException e) {
            System.out.println(e.getMessage());
        }
    }
}
