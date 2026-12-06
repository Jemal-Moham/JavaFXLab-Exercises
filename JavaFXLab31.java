//PasswordField
package javafxlab31;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;


public class JavaFXLab31 extends Application  {


    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("PasswordField Experiment 1");

        PasswordField passwordField = new PasswordField();
        Button button = new Button("Click to get password");
        TextField tf = new TextField ();
        button.setOnAction((ActionEvent action) -> {
            System.out.println(passwordField.getText());
            tf.setText("Clicked!");
        });



        HBox hbox = new HBox(passwordField,button,tf);

        Scene scene = new Scene(hbox, 200, 100);
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}

