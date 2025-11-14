package ybvrs;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 *
 * @author Youness Benaguida
 */
public class YBVRMS extends Application {
    
    // Variables to track mouse offset
    private double xOffset = 0;
    private double yOffset = 0;
    
    @Override
    public void start(Stage stage) throws Exception {
        
//        System.out.println(getClass().getResource("FXML.fxml"));
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ybvrs/fxml/login.fxml"));

        Parent root = loader.load();
        
        Scene scene = new Scene(root);
        stage.setTitle("YB Vehicle Rent Management System");
        stage.setScene(scene);
        // Set the stage style to UNDECORATED
        stage.initStyle(StageStyle.UNDECORATED);
        // Set the stage Unresizable
        stage.setResizable(false);
        // Add functionality to drag the window
        root.setOnMousePressed(event -> {
            xOffset = event.getSceneX();
            yOffset = event.getSceneY();
        });

        root.setOnMouseDragged(event -> {
            stage.setX(event.getScreenX() - xOffset);
            stage.setY(event.getScreenY() - yOffset);
        });
        
        stage.show();
        
        // Get screen bounds
        javafx.geometry.Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        // Set X and Y to center the stage
        stage.setX((screenBounds.getWidth() - stage.getWidth()) / 2);
        stage.setY((screenBounds.getHeight() - stage.getHeight()) / 2);
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
