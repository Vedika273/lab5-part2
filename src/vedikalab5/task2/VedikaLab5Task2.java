/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vedikalab5.task2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 *
 * @author Vedika
 */
public class VedikaLab5Task2 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        
       // ComboBoxes for each category (empty for now)
        ComboBox<MenuItem> beverageBox = new ComboBox<>();
        ComboBox<MenuItem> appetizerBox = new ComboBox<>();
        ComboBox<MenuItem> mainCourseBox = new ComboBox<>();
        ComboBox<MenuItem> dessertBox = new ComboBox<>();
        
        
        Label tipTextLabel = new Label("Tip (0% - 20%):");
        Slider tipSlider = new Slider(0, 20, 0);
        Label tipValueLabel = new Label("0%");
        HBox tipBox = new HBox(10, tipTextLabel, tipSlider, tipValueLabel);
        tipBox.setAlignment(Pos.CENTER_LEFT);
        
        //labels 
        Label subtotalLabel = new Label("Subtotal: $0.00");
        Label taxLabel = new Label("Tax (7%): $0.00");
        Label tipLabel = new Label("Tip: $0.00");
        Label totalLabel = new Label("Total: $0.00");

        // Clear button
        Button clearButton = new Button("Clear Bill");
        
         // Layout
        GridPane root = new GridPane();
        root.setPadding(new Insets(20));
        root.setHgap(15);
        root.setVgap(12);
        root.setAlignment(Pos.CENTER);

        root.add(new Label("Beverage:"), 0, 0);
        root.add(beverageBox, 1, 0);

        root.add(new Label("Appetizer:"), 0, 1);
        root.add(appetizerBox, 1, 1);

        root.add(new Label("Main Course:"), 0, 2);
        root.add(mainCourseBox, 1, 2);

        root.add(new Label("Dessert:"), 0, 3);
        root.add(dessertBox, 1, 3);

        root.add(tipBox, 0, 4, 2, 1);

        root.add(subtotalLabel, 0, 5, 2, 1);
        root.add(taxLabel, 0, 6, 2, 1);
        root.add(tipLabel, 0, 7, 2, 1);
        root.add(totalLabel, 0, 8, 2, 1);

        root.add(clearButton, 0, 9, 2, 1);

        Scene scene = new Scene(root, 480, 420);
        stage.setTitle("Restaurant Bill Calculator - Layout");
        stage.setScene(scene);
        stage.show();
    }
    
}
