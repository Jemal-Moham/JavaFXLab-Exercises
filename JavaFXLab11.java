//creating FlowPane layout with Button control and adding the layout to the scene
package javafxlab11;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;


/**
 *
 * @author user
 */
public class JavaFXLab11 extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("JavaFX Lab11");
        FlowPane root = new FlowPane(); 
        root.setVgap(6); 
        root.setHgap(5); 
        root.setPrefWrapLength(250);
root.getChildren().add(new Button("Start"));
root.getChildren().add(new Button("Stop")); 
root.getChildren().add(new Button("Reset")); 
Scene scene = new Scene(root,300,200);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
