import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application{
    public static void main (String[] args) {
        launch(args);
        System.out.println("Hello world!");
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.show();
    }


}