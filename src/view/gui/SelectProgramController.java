package view.gui;

import controller.Controller;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.PrgState;
import model.adt.*;
import model.expressions.*;
import model.statements.*;
import model.types.*;
import model.values.*;
import repository.IRepository;
import repository.Repository;

import java.util.List;

public class SelectProgramController {

    public void start(Stage stage) {
        ListView<String> listView = new ListView<>();

        List<IStmt> programs = List.of(
                getEx1(),
                getEx2(),
                getEx3(),
                getEx4(),
                getEx5(),
                getEx6(),
                getEx7()
        );

        listView.setItems(FXCollections.observableArrayList(
                "Example 1",
                "Example 2",
                "Example 3",
                "Example 4",
                "Example 5",
                "Example 6",
                "Example 7 lock"
        ));

        listView.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                int index = listView.getSelectionModel().getSelectedIndex();
                if (index >= 0) {
                    openMainWindow(programs.get(index));
                }
            }
        });

        VBox root = new VBox(10, listView);
        Scene scene = new Scene(root, 400, 300);
        stage.setScene(scene);
        stage.setTitle("Select Program");
        stage.show();
    }

    private void openMainWindow(IStmt stmt) {
        PrgState prg = new PrgState(
                new MyStack<>(),
                new MyDictionary<>(),
                new MyList<>(),
                new MyFileTable(),
                new MyHeap(),
                new MyLockTable(),
                stmt
        );

        IRepository repo = new Repository("log_gui.txt");
        repo.addPrg(prg);

        Controller controller = new Controller(repo);
        new ProgramStateController(controller).start(new Stage());
    }


    private IStmt getEx1() {
        return new CompStmt(
                new VarDeclStmt("v", new IntType()),
                new CompStmt(
                        new AssignStmt("v", new ValueExpression(new IntValue(2))),
                        new PrintStmt(new VariableExpression("v"))
                )
        );
    }

    private IStmt getEx2() {
        return new CompStmt(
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
    }


    private IStmt getEx3() {
        return new CompStmt(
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
    }

    private IStmt getEx4() {
        return new CompStmt(
                new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(
                        new NewStmt("v", new ValueExpression(new IntValue(20))),
                        new CompStmt(
                                new PrintStmt(new ReadHeapExp(new VariableExpression("v"))),
                                new WriteHeapStmt("v", new ValueExpression(new IntValue(30)))
                        )
                )
        );
    }

    private IStmt getEx5() {
        return new CompStmt(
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
                                                new ArithExp('-',
                                                        new VariableExpression("v"),
                                                        new ValueExpression(new IntValue(1)))
                                        )
                                )
                        )
                )
        );
    }

    private IStmt getEx6() {
        return new CompStmt(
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
    }

    //Ref int v1;
    //Ref int v2;
    //int x; //ce loc protejeaza v1
    //int q; //protejeza v2
    //
    //new(v1, 20);
    //new(v2, 30);
    //newLock(x);
    //
    //fork(  //2 thread uri simultan
    //    fork(
    //        lock(x);
    //        wh(v1, rh(v1) - 1);
    //        unlock(x)
    //    );
    //    lock(x);
    //    wh(v1, rh(v1) * 10);
    //    unlock(x)
    //);
    //
    //newLock(q);
    //
    //fork(
    //    fork(
    //        lock(q);
    //        wh(v2, rh(v2) + 5);
    //        unlock(q)
    //    );
    //    lock(q);
    //    wh(v2, rh(v2) * 10);
    //    unlock(q)
    //);
    //
    //nop;
    //nop;
    //nop;
    //nop;
    //
    //lock(x);
    //print(rh(v1));
    //unlock(x);
    //
    //lock(q);
    //print(rh(v2));
    //unlock(q);
    private IStmt getEx7() {
        return new CompStmt(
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
                                                                                                        new WriteHeapStmt(
                                                                                                                "v1",
                                                                                                                new ArithExp(
                                                                                                                        '*',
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
                                                                                                                                        new ArithExp(
                                                                                                                                                '+',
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
                                                                                                                                new ArithExp(
                                                                                                                                        '*',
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
                                                                                                                new NopStmt(),
                                                                                                                new CompStmt(
                                                                                                                        new NopStmt(),
                                                                                                                        new CompStmt(
                                                                                                                                new LockStmt("x"),
                                                                                                                                new CompStmt(
                                                                                                                                        new PrintStmt(
                                                                                                                                                new ReadHeapExp(new VariableExpression("v1"))
                                                                                                                                        ),
                                                                                                                                        new CompStmt(
                                                                                                                                                new UnlockStmt("x"),
                                                                                                                                                new CompStmt(
                                                                                                                                                        new LockStmt("q"),
                                                                                                                                                        new CompStmt(
                                                                                                                                                                new PrintStmt(
                                                                                                                                                                        new ReadHeapExp(new VariableExpression("v2"))
                                                                                                                                                                ),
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
                        )
                )
        );
    }

}
