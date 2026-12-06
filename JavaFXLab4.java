/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javafxlab4;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 *
 * Java program that shows stage life cycle
 */

public class JavaFXLab4 extends Application {
   
@Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("My First JavaFX App");
        

primaryStage.show();
//Creating a Stage
Stage stage = new Stage();
/* meaning it will block all other windows (stages) opened by this JavaFX application.*/
        stage.initModality(Modality.APPLICATION_MODAL);

/*you can be notified when the user clicks the button with the X on, 
in the upper right corner of the Stage window.*/

primaryStage.setOnCloseRequest((event) -> {
    System.out.println("Closing Stage");
});
/*The Stage hiding event listener is called before the Stage is being hidden*/
primaryStage.setOnHiding((event) -> {
    System.out.println("Hiding Stage");
});
/*The Stage hidden event listener is called after the Stage is hidden*/
primaryStage.setOnHidden((event) -> {
    System.out.println("Stage hidden");
});
/*The Stage showing event listener is called after the Stage is requested shown, 
but before the Stage is shown.*/
primaryStage.setOnShowing((event) -> {
    System.out.println("Showing Stage");
});
/*The Stage shown event listener is called after the Stage is shown. */
primaryStage.setOnShown((event) -> {
    System.out.println("Stage Shown");
});





stage.show();

    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
