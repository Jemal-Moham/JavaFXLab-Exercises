//creating VBox layout with label control using Separator
package javafxlab12;

import java.awt.Font;
import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFXLab12 extends Application {

  public static void main(String[] args) {
    launch(args);
  }

  @Override
  public void start(Stage primaryStage) {

    Label label1 = new Label("Component 1");
    Label label2 = new Label("Component 2");
    
    Separator separator = 
        new Separator(Orientation.HORIZONTAL);

    VBox vBox = new VBox(label1, separator, label2);
    Scene scene = new Scene(vBox);

    primaryStage.setScene(scene);
    primaryStage.setTitle("JavaFX App");

    primaryStage.show();
  }
}

