//ToggleButton
package javafxlab27;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

import javafx.scene.text.FontWeight;
import javafx.stage.Stage;



/**
 *
 * @author user
 */
public class JavaFXLab27 extends Application {
    
    @Override
        public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("HBox Experiment 1");


        ToggleButton toggleButton1 = new ToggleButton("Left");
Font arialFontBold36  = Font.font("Arial", FontWeight.BOLD, 36);
toggleButton1.setText("New Text");
toggleButton1.setFont(arialFontBold36);
boolean isSelected = toggleButton1.isSelected();

        HBox hbox = new HBox(toggleButton1);


        Scene scene = new Scene(hbox, 200, 100);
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
