package dk.easv.exercise431;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ValidationApplicationView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Validation Application!");
        stage.setScene(scene);
        stage.show();
    }
}
