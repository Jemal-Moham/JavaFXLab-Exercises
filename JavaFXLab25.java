//MenuBar
package javafxlab25;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;



public class JavaFXLab25 extends Application  {


    @Override
    public void start(Stage primaryStage) throws Exception {
       

        Menu menu = new Menu("Menu 1");

RadioMenuItem choice1Item = new RadioMenuItem("Choice 1");
RadioMenuItem choice2Item = new RadioMenuItem("Choice 2");
RadioMenuItem choice3Item = new RadioMenuItem("Choice 3");

ToggleGroup toggleGroup = new ToggleGroup();
toggleGroup.getToggles().add(choice1Item);
toggleGroup.getToggles().add(choice2Item);
toggleGroup.getToggles().add(choice3Item);

menu.getItems().add(choice1Item);
menu.getItems().add(choice2Item);
menu.getItems().add(choice3Item);

MenuBar menuBar = new MenuBar();
menuBar.getMenus().add(menu);


        HBox hbox = new HBox(menuBar);

        Scene scene = new Scene(hbox, 200, 100);
        primaryStage.setScene(scene);
         primaryStage.setTitle("ImageView Experiment 1");
        primaryStage.show();
    }
    

    public static void main(String[] args) {
        Application.launch(args);
    }

}

