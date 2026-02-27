package view.gui;
import controller.Controller;
import exception.MyException;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.PrgState;
import model.values.IValue;
import java.util.Map;

public class ProgramStateController {
    private final Controller controller;
    private int stepCount = 0;

    private TextField nrPrgStates;
    private Label stepLabel; //pasul curent

    private ListView<Integer> prgIdList;
    private ListView<String> exeStackView;
    private ListView<String> outView;
    private ListView<String> fileTableView;

    private TableView<Map.Entry<Integer, IValue>> heapTable;
    private TableView<Map.Entry<String, IValue>> symTable;

    public ProgramStateController(Controller controller) {
        this.controller = controller;
    }
    public void start(Stage stage) {
        nrPrgStates = new TextField();
        nrPrgStates.setEditable(false); //nu poate modif utilizatorul

        stepLabel = new Label("Step: 0");
        Button oneStepBtn = new Button("Run one step");
        oneStepBtn.setOnAction(e -> runOneStep());

        Button backBtn = new Button("Select another example");
        backBtn.setOnAction(e -> {
            stage.close();
            new SelectProgramController().start(new Stage());
        });

        VBox top = new VBox(8,
                new Label("Nr PrgStates"),
                nrPrgStates,
                oneStepBtn,
                backBtn,
                stepLabel
        );

        prgIdList = new ListView<>();
        exeStackView = new ListView<>();

        VBox left = new VBox(10,
                new Label("Prg IDs"),
                prgIdList,
                new Label("ExeStack"),
                exeStackView
        );

        heapTable = new TableView<>();
        symTable = new TableView<>();
        initHeapTable();
        initSymTable();

        VBox center = new VBox(10,
                new Label("Heap"),
                heapTable,
                new Label("SymTable"),
                symTable
        );

        outView = new ListView<>();
        fileTableView = new ListView<>();

        VBox right = new VBox(10,
                new Label("Out"),
                outView,
                new Label("FileTable"),
                fileTableView
        );

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));
        root.setTop(top);
        root.setLeft(left);
        root.setCenter(center);
        root.setRight(right);

        prgIdList.getSelectionModel().selectedItemProperty()
                .addListener((a, b, c) -> updateSelectedPrg());

        updateAll();
        Scene scene = new Scene(root, 1000, 600);
        scene.getStylesheets().add(
                getClass().getResource("style.css").toExternalForm()
        );

        stage.setTitle("Program State");
        stage.setScene(scene);
        stage.show();
    }

    private void initHeapTable() {
        TableColumn<Map.Entry<Integer, IValue>, Integer> addr =
                new TableColumn<>("Address");
        addr.setCellValueFactory(e ->
                new SimpleIntegerProperty(e.getValue().getKey()).asObject());

        TableColumn<Map.Entry<Integer, IValue>, String> val =
                new TableColumn<>("Value");
        val.setCellValueFactory(e ->
                new SimpleStringProperty(e.getValue().getValue().toString()));

        heapTable.getColumns().addAll(addr, val);
    }

    private void initSymTable() {
        TableColumn<Map.Entry<String, IValue>, String> var =
                new TableColumn<>("Variable");
        var.setCellValueFactory(e ->
                new SimpleStringProperty(e.getValue().getKey()));

        TableColumn<Map.Entry<String, IValue>, String> val =
                new TableColumn<>("Value");
        val.setCellValueFactory(e ->
                new SimpleStringProperty(e.getValue().getValue().toString()));

        symTable.getColumns().addAll(var, val);
    }


    private void runOneStep() {
        try {
            controller.oneStepForAllPrg(controller.getRepo().getPrgList());

            stepCount++;
            stepLabel.setText("Step: " + stepCount);

            updateAll();
            updateSelectedPrg();
            boolean allDone = controller.getRepo().getPrgList().stream()
                    .allMatch(p -> p.getExeStack().isEmpty());

            if (allDone) {
                new Alert(Alert.AlertType.INFORMATION,
                        "Program finished execution.").showAndWait();
            }

        } catch (MyException e) {

        }
    }


    private void updateAll() {
        var prgList = controller.getRepo().getPrgList();

        //  salvez selecția curentă
        Integer selectedId = prgIdList.getSelectionModel().getSelectedItem();

        nrPrgStates.setText(String.valueOf(prgList.size()));

        prgIdList.setItems(FXCollections.observableArrayList(
                prgList.stream().map(PrgState::getId).toList()
        ));

        if (selectedId != null && prgList.stream().anyMatch(p -> p.getId() == selectedId)) {
            // reselectez ce era selectat
            prgIdList.getSelectionModel().select(selectedId);
        } else if (!prgList.isEmpty()) {
            //  fallback
            prgIdList.getSelectionModel().selectFirst();
        }
    }


    private void updateSelectedPrg() {
        Integer id = prgIdList.getSelectionModel().getSelectedItem();
        if (id == null) return;

        PrgState prg = controller.getRepo().getPrgList()
                .stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .get();

        exeStackView.setItems(FXCollections.observableArrayList(
                prg.getExeStack().getReversed()
                        .stream()
                        .map(Object::toString)
                        .toList()
        ));

        outView.setItems(FXCollections.observableArrayList(
                prg.getOut().getList()
                        .stream()
                        .map(Object::toString)
                        .toList()
        ));

        fileTableView.setItems(FXCollections.observableArrayList(
                prg.getFileTable().getContent()
                        .keySet()
                        .stream()
                        .map(v -> v.getVal())
                        .toList()
        ));

        heapTable.setItems(FXCollections.observableArrayList(
                prg.getHeap().getContent().entrySet()
        ));

        symTable.setItems(FXCollections.observableArrayList(
                prg.getSymTable().getContent().entrySet()
        ));
    }
}

