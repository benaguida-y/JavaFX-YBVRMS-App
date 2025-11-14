package ybvrs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import ybvrs.database;
import ybvrs.getData;

public class YBVRMSController implements Initializable {
    
    @FXML
    private AnchorPane login_form;
    
    @FXML
    private TextField username;
    
    @FXML
    private PasswordField password;
    
    @FXML
    private Button loginBtn;
    
    @FXML
    private Button exit;
    
    // Database Tools
    private Connection connect;
    private PreparedStatement prepare;
    private ResultSet result;
    //
    
    public void loginAdmin(){
        
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        connect = database.ConnectDb();
        Alert alert;
        
        try{
           prepare = connect.prepareStatement(sql);
           prepare.setString(1, username.getText());
           prepare.setString(2, password.getText());
           
           result = prepare.executeQuery();
           
           
           if(username.getText().isEmpty() || password.getText().isEmpty()){
               alert = new Alert(AlertType.ERROR);
               alert.setHeaderText(null);
               alert.setContentText("Please fill in all blank fields!");
               alert.showAndWait();
           }else {
                if(result.next()){
                    
                    getData.username = username.getText();
                    
                    String fullName = result.getString("full_name");
                    getData.fullName = fullName;
                    
                    String userRole = result.getString("role");
                    getData.userRole = userRole;
                    
                    alert = new Alert(AlertType.INFORMATION);
                    alert.setHeaderText(null);
                    alert.setContentText("Login Successfull!");
//                    alert.showAndWait();

                    //HIDE LOGIN FORM
                    loginBtn.getScene().getWindow().hide();
                    
                    // LINK DASHBOARD FORM
                    Parent root = FXMLLoader.load(getClass().getResource("/ybvrs/fxml/dashboard.fxml"));
                    System.out.println(getClass().getResource("/fxml/dashboard.fxml"));

                    Stage stage = new Stage();
                    Scene scene = new Scene(root);
                    stage.setTitle("YB Vehicle Rent Management System");
                    
                    stage.setScene(scene);
                    stage.setMaximized(true);
                    stage.show();
                }else {
                    alert = new Alert(AlertType.ERROR);
                    alert.setHeaderText(null);
                    alert.setContentText("Wrong Username or Password!");
                    alert.showAndWait();
                }
           }      
        } catch(Exception e){e.printStackTrace();}    
    }

    public void exit(){
        System.exit(0);
    }
    

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    
    
}

