import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        // Load FXML from "FXML/test.fxml"
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/test.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("JavaFX FXML App");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
