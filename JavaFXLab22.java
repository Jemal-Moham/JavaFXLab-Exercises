//FileChooser
package javafxlab22;

import java.io.File;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
public class JavaFXLab22 extends Application{
@Override
public void start(Stage primaryStage) throws Exception {
// TODO Auto-generated method stub
FileChooser file = new FileChooser();
file.setTitle("Open File");
file.setInitialFileName("myfile.txt");
file.getExtensionFilters().addAll(
     new FileChooser.ExtensionFilter("Text Files", "*.txt")
    ,new FileChooser.ExtensionFilter("HTML Files", "*.htm")
);

file.showOpenDialog(primaryStage);
HBox root = new HBox();
root.setSpacing(20);
Scene scene = new Scene(root,350,100); 
primaryStage.setScene(scene); 
primaryStage.setTitle("FileChooser Example"); 
primaryStage.show();
}

    public static void main(String[] args) {
        launch(args);
    }
    
}
