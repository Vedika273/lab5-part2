/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vedikalab5.task2;

import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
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
        
        //labels 
        Label subtotalLabel = new Label("Subtotal: $0.00");
        Label taxLabel = new Label("Tax (7%): $0.00");
        Label tipLabel = new Label("Tip: $0.00");
        Label totalLabel = new Label("Total: $0.00");

        // Clear button
        Button clearButton = new Button("Clear Bill");
        
        
        
        
         stage.show();
    }
    
}
