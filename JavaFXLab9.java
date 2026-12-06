//creating StackPane layout with Button control
package javafxlab9;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class JavaFXLab9 extends Application {
    
    @Override
public void start(Stage primaryStage) throws Exception { 
Button btn1 = new Button("Button 1 on bottom ");
Button btn2 = new Button("Button 2 on top");
        StackPane stackpane = new StackPane();
        ahmed.getChildren().addAll(btn1,btn2);
        
        Scene scene = new Scene( stackpane, 300, 250);
        
        primaryStage.setTitle("Stage with StackPane ");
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
