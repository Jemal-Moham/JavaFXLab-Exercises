//TextField, TextArea to create panel
package javafxlab30;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;


public class JavaFXLab30 extends Application  {


    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("HBox Experiment 1");

        TextField textField = new TextField();
        TextArea ta = new  TextArea();
        textField.setText("Initial value");
 Button button = new Button("Click to get text");
 button.setOnAction(action -> {
            System.out.println(textField.getText());
            
        });

        HBox hbox = new HBox(textField,button,ta);

        Scene scene = new Scene(hbox, 200, 100);
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}

