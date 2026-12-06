/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafxlab40;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
public class JavaFXLab40 extends Application{
@Override
public void start(Stage primaryStage) throws Exception {
// TODO Auto-generated method stub
primaryStage.setTitle("Circle Example");

Group group = new Group();
Circle circle = new Circle(); 
circle.setCenterX(200); 
circle.setCenterY(200); 
circle.setRadius(100); 
circle.setFill(Color.RED); 
group.getChildren().addAll(circle);
Scene scene = new Scene(group,400,500,Color.AQUA); 
primaryStage.setScene(scene);
primaryStage.show();
}
public static void main(String[] args) {
launch(args);
}

}

