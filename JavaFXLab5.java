//creating scene using mouse setcursor option 
package javafxlab5;

import javafx.application.Application;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author user
 */
public class JavaFXLab5 extends Application {
    
    @Override
    public void start(Stage primaryStage) {   
       //create vBox layout
        VBox  vBox  = new VBox();
        //Create scene
        Scene scene = new Scene(vBox);
        scene.setCursor(Cursor.MOVE);
        /*
	Cursor.CLOSED_HAND
	Cursor.CROSSHAIR
	Cursor.DEFAULT
	Cursor.HAND
	Cursor.WAIT
	Cursor.H_RESIZE
	Cursor.V_RESIZE
	Cursor.MOVE
	Cursor.TEXT
*/
        
        primaryStage.setTitle("JavaFx stage with scene");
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
