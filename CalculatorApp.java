// Unnikrishnan Satheeshkumar
// lab 5
//STARTER CODE
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
 
public class CalculatorApp extends Application {
 
    @Override
    public void start(Stage primaryStage) {
 
        // Step 1: Create TextFields for input
         TextField input1 = new TextField();
        input1.setPromptText("Enter first number");
        TextField input2 = new TextField();
        input2.setPromptText("Enter second number");
 
        // Step 2: Create Buttons for operations
        Button addButton = new Button("+");
        Button subtractButton = new Button("-");
        Button multiplyButton = new Button("*");
        Button divideButton = new Button("/");
 
        // Step 3: Create Label for result
        Label resultLabel = new Label("Result will appear here");
 
        // Step 4: HBox for buttons
       
        // Step 5: VBox main layout
       
        // Step 6: Event handling for buttons
       
        // Step 7: Create scene and show stage
       
    }
 
    public static void main(String[] args) {
        launch(args);
    }
}
 
//TASKS TO COMPLETE(SUBMIT SCREENSHOTS FOR ALL TASKS)
 
//TODO:Enter numbers in the two TextFields.
 
//TODO:Click any operation button to see the result in the Label.
 
//TODO:Test for division by zero. 
 
//TODO:Try entering invalid input (letters) and observe program behavior (optional: you can handle exceptions for invalid input).