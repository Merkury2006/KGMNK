package vsu.cs.kgtasklect1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("mainwindow.fxml"));

        MainService mainService = new MainService();
        MainController mainController = new MainController(mainService);

        fxmlLoader.setController(mainController);

        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        stage.setTitle("МНК");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}