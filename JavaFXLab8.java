//creating VBOX layout with Button control and adding the layout to the scene
package javafxlab8;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class JavaFXLab8 extends Application {
    
    @Override
public void start(Stage primaryStage) throws Exception { 
Button btn3 = new Button("Submit"");
Button btn2 = new Button("Button 2");
Button btn1 = new Button("Button 1");
VBox root = new VBox();
Scene scene = new Scene(root,200,200);
root.getChildren().addAll(btn1,btn2,btn3); 
primaryStage.setScene(scene); 
primaryStage.show();
}
public static void main(String[] args) {
    launch(args);
}

}    
        
        
