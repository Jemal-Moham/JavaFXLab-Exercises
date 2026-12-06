//ToolBar
package javafxlab33;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class JavaFXLab33 extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("JavaFX App");

        ToolBar toolBar = new ToolBar();
        toolBar.setOrientation(Orientation.VERTICAL);

        Button button1 = new Button("Button 1");
        toolBar.getItems().add(button1);
        toolBar.getItems().add(new Separator());
        Tooltip tooltip1 = new Tooltip("Click here to creates a new file");
        tooltip1.setTextAlignment(TextAlignment.RIGHT);
        button1.setTooltip(tooltip1);
        Tooltip tooltip2 = new Tooltip("Click here");
        Button button2 = new Button("Button 2");
        toolBar.getItems().add(button2);
        toolBar.getItems().add (new Separator());
        
        Button button3 = new Button("File");
        toolBar.getItems().add(button3);
        VBox vBox = new VBox(toolBar);

        Scene scene = new Scene(vBox, 960, 600);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

}

