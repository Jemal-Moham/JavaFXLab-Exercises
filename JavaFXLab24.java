//Menu item
package javafxlab24;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;



public class JavaFXLab24 extends Application  {


    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("ImageView Experiment 1");


        MenuItem menuItem1 = new MenuItem("Option 1");
        MenuItem menuItem2 = new MenuItem("Option 2");
        MenuItem menuItem3 = new MenuItem("Option 3");

        MenuButton menuButton = new MenuButton("Options", null, menuItem1, menuItem2, menuItem3);
        Font font = Font.font("Times New Roman", FontWeight.BOLD, 36);
menuButton.setFont(font);
CheckMenuItem checkMenuItem = new CheckMenuItem("Check this!");
Menu menu = new Menu("Menu 1");
menu.getItems().add(checkMenuItem);


menuButton.setFont(font);
menuItem3.setOnAction(event -> {
    System.out.println("Option 3 selected via Lambda");
});
menuItem2.setOnAction(event -> {
    System.out.println("Option 2 selected via Lambda");
});
        HBox hbox = new HBox(menuButton);

        Scene scene = new Scene(hbox, 200, 100);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    

    public static void main(String[] args) {
        Application.launch(args);
    }

}

