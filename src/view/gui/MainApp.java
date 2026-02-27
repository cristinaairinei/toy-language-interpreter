package view.gui;

import javafx.application.Application;
import javafx.stage.Stage;


public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) { //prima fereastra a aplicatiei pt select progr
        SelectProgramController selectController = new SelectProgramController();
        selectController.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
//javafx->start stage