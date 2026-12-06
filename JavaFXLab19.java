// creating progress
package javafxlab19;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
public class JavaFXLab19 extends Application {
@Override
public void start(Stage primaryStage) throws Exception {
StackPane root = new StackPane(); 
ProgressBar progress = new ProgressBar(); 
ProgressBar p2 = new ProgressBar();
p2.setProgress(0.75f);
root.getChildren().addAll(progress,p2);
Scene scene = new Scene(root,300,200); 
primaryStage.setScene(scene);
primaryStage.setTitle("Progress Bar Example");
primaryStage.show();
}
    public static void main(String[] args) {
        launch(args);
    }
    
}
