//creating borderpane layout
package javafxlab6;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
public class JavaFXLab6 extends Application {
@Override
public void start(Stage primaryStage) throws Exception {
BorderPane BPane = new BorderPane();
BPane.setTop(new Label("Top BorderPane"));
BPane.setLeft(new Label("Left BorderPane"));
BPane.setRight(new Label("Right BorderPane"));
BPane.setCenter(new Label("Centre BorderPane"));
BPane.setBottom(new Label("Bottom BorderPane"));
Scene scene = new Scene(BPane,600,400);
primaryStage.setScene(scene);
primaryStage.show();
}
    public static void main(String[] args) {
        launch(args);
    } 
}

