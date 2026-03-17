// pacchetti:
package app;

// frameworks - librerie:
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;



// class main contenitore esecuzione main runner prog:
public class Main extends Application {

  @Override
  public void start(Stage stage) throws Exception {
    Scene scene = new Scene(
      FXMLLoader.load(getClass().getResource("/view/login.fxml"))
    );
    

    stage.setTitle("Login App");
    stage.setScene(scene);
    stage.show();
  }

  // main runner prog:
  public static void main(String[] args) {

    // avvio programma:
    launch();

  }
}