/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafxlab1;

import javafx.application.Application;
import javafx.stage.Stage;
public class JavaFXLab1 extends Application{

@Override
public void start(Stage primaryStage) throws Exception {
primaryStage.setTitle("My First JavaFX App");
     
primaryStage.show();
//Creating a Stage
Stage stage = new Stage();
//stage position
stage.setX(50);
stage.setY(50);
//stage width and height
stage.setWidth(600);
stage.setHeight(300);
//Showing a Stage
//stage.show();
stage.showAndWait();
    }
public static void main(String[] args) {
        Application.launch(args);
    }

}

    
    
