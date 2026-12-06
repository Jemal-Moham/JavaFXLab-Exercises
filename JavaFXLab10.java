//creating GridPane layout with Button, label and textfields control and adding the layout to the scene
package javafxlab10;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
/**
 *
 * @author user
 */
public class JavaFXLab10 extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Stage s = new Stage();
          Label first_name=new Label("First Name"); 
            Label last_name=new Label("Last Name"); 
            TextField tf1=new TextField();
TextField tf2=new TextField();
Button Submit=new Button ("Submit");
Button cancel=new Button ("Cancel");
GridPane root=new GridPane();
Scene scene = new Scene(root,400,200); 
root.addRow(0, first_name,tf1);
root.addRow(1, last_name,tf2); 
root.addRow(2, Submit,cancel); 
s.setScene(scene); 
        s.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
    
}
