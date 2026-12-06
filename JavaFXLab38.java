/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafxlab38;

import static java.awt.SystemColor.text;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene; 
import javafx.scene.paint.Color; 
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture; 
import javafx.scene.text.FontWeight; 
import javafx.scene.text.Text;
import javafx.stage.Stage;
public class JavaFXLab38 extends Application{ @Override
public void start(Stage primaryStage) throws Exception {

Text text = new Text();
text.setX(100);
text.setY(20);
text.setFont(Font.font("Abyssinica SIL",FontWeight.EXTRA_BOLD,FontPosture.REGULAR,25)); 
text.setFill(Color.BLUE);// setting colour of the text to blue text.setStroke(Color.BLACK); // setting the stroke for the text
text.setStrokeWidth(1); // setting stroke width to 2
text.setText("Welcome to 3rd Year Class"); 
Group root = new Group();
Scene scene = new Scene(root,500,200); 
root.getChildren().add(text); 
primaryStage.setScene(scene); 
primaryStage.setTitle("Text Example"); 
primaryStage.show();
}
public static void main(String[] args) {

launch(args);
}
}
