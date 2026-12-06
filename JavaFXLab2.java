/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafxlab2;

import javafx.application.Application;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 *
 * @author user
 */
public class JavaFXLab2 extends Application {
   
@Override
public void start(Stage primaryStage) throws Exception {
primaryStage.setTitle("My First JavaFX App");
primaryStage.show();
//Creating a Stage Modality
Stage stage = new Stage();
/* meaning it will block all other windows (stages) opened by this JavaFX application.*/
        stage.initModality(Modality.APPLICATION_MODAL);
/*Modality.WINDOW_MODAL option means that the newly created Stage will block 
        the Stage window that "owns" the newly created Stage, but only that.*/
        stage.initModality(Modality.WINDOW_MODAL);
//Stage will not block any other windows opened in this application. 

        stage.initModality(Modality.NONE);
           stage.initOwner(primaryStage);
//stage Style
stage.initStyle(StageStyle.DECORATED);
stage.initStyle(StageStyle.UNDECORATED);
stage.initStyle(StageStyle.TRANSPARENT);
stage.initStyle(StageStyle.UNIFIED);
stage.initStyle(StageStyle.UTILITY);
stage.show();
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
