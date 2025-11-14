package ybvrs;

import java.io.File;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.scene.chart.XYChart;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;


public class dashboardController implements Initializable{

    @FXML
    private TableColumn<clientData, String> clients_col_brand;

    @FXML
    private TableColumn<clientData, String> clients_col_cin;

    @FXML
    private TableColumn<clientData, String> clients_col_clientId;

    @FXML
    private TableColumn<clientData, String> clients_col_dateRented;

    @FXML
    private TableColumn<clientData, String> clients_col_dateReturn;

    @FXML
    private TableColumn<clientData, String> clients_col_driversLicense;

    @FXML
    private TableColumn<clientData, String> clients_col_fullName;

    @FXML
    private TableColumn<clientData, String> clients_col_licensePlate;

    @FXML
    private TableColumn<clientData, String> clients_col_model;

    @FXML
    private TableColumn<clientData, String> clients_col_phone;

    @FXML
    private TableColumn<clientData, String> clients_col_price;

    @FXML
    private AnchorPane clients_form;

    @FXML
    private TableView<clientData> clients_tableView;
    
    @FXML
    private Label user_role;
    
    @FXML
    private Button clients_btn;

    @FXML
    private Label home_availableVehicles;

    @FXML
    private Button home_btn;

    @FXML
    private LineChart<?, ?> home_clientChart;

    @FXML
    private AnchorPane home_form;

    @FXML
    private BarChart<?, ?> home_incomeChart;

    @FXML
    private Label home_totalClients;

    @FXML
    private Label home_totalIncome;

    @FXML
    private Button logoutBtn;

    @FXML
    private AnchorPane main_form;

    @FXML
    private Button rentsBtn;

    @FXML
    private TextField rents_amount;

    @FXML
    private Label rents_balance;

    @FXML
    private ComboBox<String> rents_brand;

    @FXML
    private Button rents_btn;

    @FXML
    private TextField rents_cin;

    @FXML
    private TableColumn<vehicleData, String> rents_col_brand;

    @FXML
    private TableColumn<vehicleData, String> rents_col_insurance;

    @FXML
    private TableColumn<vehicleData, String> rents_col_licensePlate;

    @FXML
    private TableColumn<vehicleData, String> rents_col_model;

    @FXML
    private TableColumn<vehicleData, String> rents_col_price;

    @FXML
    private TableColumn<vehicleData, String> rents_col_status;

    @FXML
    private TableColumn<vehicleData, String> rents_col_type;

    @FXML
    private TableColumn<vehicleData, String> rents_col_vehicleId;

    @FXML
    private TableColumn<vehicleData, String> rents_col_year;

    @FXML
    private DatePicker rents_dateRented;

    @FXML
    private DatePicker rents_dateReturn;

    @FXML
    private TextField rents_driverLicense;

    @FXML
    private AnchorPane rents_form;

    @FXML
    private TextField rents_fullName;

    @FXML
    private ComboBox<String> rents_licensePlate;

    @FXML
    private ComboBox<String> rents_model;

    @FXML
    private TextField rents_phone;

    @FXML
    private TableView<vehicleData> rents_tableView;

    @FXML
    private Label rents_total;

    @FXML
    private Label username;

    @FXML
    private Button vehicles_addBtn;

    @FXML
    private TextField vehicles_brand;

    @FXML
    private Button vehicles_btn;

    @FXML
    private Button vehicles_clearBtn;

    @FXML
    private TableColumn<vehicleData, String> vehicles_col_brand;

    @FXML
    private TableColumn<vehicleData, String> vehicles_col_insurance;

    @FXML
    private TableColumn<vehicleData, String> vehicles_col_licensePlate;

    @FXML
    private TableColumn<vehicleData, String> vehicles_col_model;

    @FXML
    private TableColumn<vehicleData, String> vehicles_col_price;

    @FXML
    private TableColumn<vehicleData, String> vehicles_col_status;

    @FXML
    private TableColumn<vehicleData, String> vehicles_col_type;

    @FXML
    private TableColumn<vehicleData, String> vehicles_col_vehicleId;

    @FXML
    private TableColumn<vehicleData, String> vehicles_col_year;

    @FXML
    private Button vehicles_deleteBtn;

    @FXML
    private AnchorPane vehicles_form;

    @FXML
    private ImageView vehicles_imageView;

    @FXML
    private Button vehicles_importBtn;

    @FXML
    private ComboBox<String> vehicles_insurance;

    @FXML
    private TextField vehicles_licensePlate;

    @FXML
    private TextField vehicles_model;

    @FXML
    private TextField vehicles_price;

    @FXML
    private TextField vehicles_search;

    @FXML
    private ComboBox<?> vehicles_status;

    @FXML
    private TableView<vehicleData> vehicles_tableView;

    @FXML
    private ComboBox<String> vehicles_type;

    @FXML
    private Button vehicles_updateBtn;

    @FXML
    private TextField vehicles_year;
    
    //Database tools
    private Connection connect;
    private PreparedStatement prepare;
    private ResultSet result;
    private Statement statement;
    
    private Image image;
    
/*______________________________________________________________*/
    
    /*_________  HOME METHODS  _________*/
    
    public void homeAvailableVehicles(){
        
        String sql = "SELECT COUNT(id) FROM vehicle WHERE status = 'Available'";
                
        connect = database.ConnectDb();
        int countAV = 0;
        
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            while(result.next()){
                countAV = result.getInt("COUNT(id)");
            }
            
            home_availableVehicles.setText(String.valueOf(countAV));
                    
        }catch(Exception e){e.printStackTrace();}   
    }
    
    public void homeTotalIncome(){
        
        String sql = "SELECT SUM(total) FROM client";
        
        
        connect = database.ConnectDb();
        double sumIncome = 0;
        
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            while(result.next()){
                sumIncome = result.getDouble("SUM(total)");
            }
            
            home_totalIncome.setText(String.valueOf(sumIncome));
                    
        }catch(Exception e){e.printStackTrace();} 
        
    }
    
    public void homeTotalClients(){
        
        String sql = "SELECT COUNT(id) FROM client";
        
        
        connect = database.ConnectDb();
        int countTC = 0;
        
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            while(result.next()){
                countTC = result.getInt("COUNT(id)");
            }
            
            home_totalClients.setText(String.valueOf(countTC));
                    
        }catch(Exception e){e.printStackTrace();}
        
    }
    
    public void homeIncomeChart(){
        
        home_incomeChart.getData().clear();
        
        String sql = "SELECT date_rented, SUM(total) FROM client GROUP BY date_rented ORDER BY TIMESTAMP(date_rented) ASC LIMIT 6";
        
        connect = database.ConnectDb();
        
        try{
            XYChart.Series chart = new XYChart.Series();
            
            
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            while(result.next()){
                chart.getData().add(new XYChart.Data(result.getString(1), result.getInt(2)));
            }
            
            home_incomeChart.getData().add(chart);
                                           
        }catch(Exception e){e.printStackTrace();} 
    }
    
    public void homeClientChart(){
        
       home_clientChart.getData().clear();
        
        String sql = "SELECT date_rented, COUNT(id) FROM client GROUP BY date_rented ORDER BY TIMESTAMP(date_rented) ASC LIMIT 4";
        
        connect = database.ConnectDb();
        
        try{
            XYChart.Series chart = new XYChart.Series();
            
            
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            while(result.next()){
                chart.getData().add(new XYChart.Data(result.getString(1), result.getInt(2)));
            }
            
            home_clientChart.getData().add(chart);
                                           
        }catch(Exception e){e.printStackTrace();}    
    }
    
    
    /*_________  HOME METHODS END  _________*/
    
/*______________________________________________________________*/
    
    /*_________  VEHICLES METHODS  _________*/
    
    public void vehicleAdd(){
        String sql = "INSERT INTO vehicle (license_plate, brand, model, year, insurance, price, status, image, date)"
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        connect = database.ConnectDb();
        
        try{
           Alert alert;
           
           if(vehicles_licensePlate.getText().isEmpty() 
                   || vehicles_brand.getText().isEmpty()
                   || vehicles_model.getText().isEmpty()
                   || vehicles_year.getText().isEmpty()
                   || vehicles_brand.getText().isEmpty()
                   || vehicles_insurance.getSelectionModel().getSelectedItem() == null
                   || vehicles_price.getText().isEmpty()
                   || vehicles_status.getSelectionModel().getSelectedItem() == null
                   || getData.path == null || getData.path.isEmpty()){
               
               alert = new Alert(AlertType.ERROR);
               alert.setTitle("Error Message");
               alert.setHeaderText(null);
               alert.setContentText("Please fill all blank fields");
               alert.showAndWait();
               
           }else {
           
                prepare = connect.prepareStatement(sql);
                prepare.setString(1, vehicles_licensePlate.getText());
                prepare.setString(2, vehicles_brand.getText());
                prepare.setString(3, vehicles_model.getText());
                prepare.setString(4, vehicles_year.getText());
                prepare.setString(5, (String)vehicles_insurance.getSelectionModel().getSelectedItem());
                prepare.setString(6, vehicles_price.getText());
                prepare.setString(7, (String)vehicles_status.getSelectionModel().getSelectedItem());

                String uri = getData.path;
                uri = uri.replace("\\","\\\\");
                prepare.setString(8, uri);
                
                Date date = new Date();
                java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                prepare.setString(9, String.valueOf(sqlDate));
                
                prepare.executeUpdate();
                
                alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("Vehicle successfully added!");
                alert.showAndWait();
                
                vehiclesShowListData();
                vehicleClear();
                        
           }
           
           
        }catch(Exception e){e.printStackTrace();}
    }
    
    public void vehicleUpdate(){
        
        String uri = getData.path;
        uri = uri.replace("\\", "\\\\");
        
        String sql ="UPDATE vehicle SET license_plate = '" + vehicles_licensePlate.getText() +
                "', brand = '" + vehicles_brand.getText() +
                "', model = '" + vehicles_model.getText() + 
                "', year = '" + vehicles_year.getText() +
                "', insurance = '" + vehicles_insurance.getSelectionModel().getSelectedItem() +
                "', price = '" + vehicles_price.getText() +
                "', status = '" + vehicles_status.getSelectionModel().getSelectedItem() +
                "', image = '" + uri +
                "' WHERE license_plate = '" + vehicles_licensePlate.getText() +
                "'";
        connect = database.ConnectDb();
        
        try{
            Alert alert;
            
            if(vehicles_licensePlate.getText().isEmpty() 
                   || vehicles_brand.getText().isEmpty()
                   || vehicles_model.getText().isEmpty()
                   || vehicles_year.getText().isEmpty()
                   || vehicles_insurance.getSelectionModel().getSelectedItem() == null
                   || vehicles_price.getText().isEmpty()
                   || vehicles_status.getSelectionModel().getSelectedItem() == null
                   || getData.path == null || getData.path.isEmpty()){
               
                alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();
               
            }else {
                alert = new Alert(AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to UPDATE vehicle : License Plate (" + vehicles_licensePlate.getText() + ")?");
                Optional<ButtonType> option = alert.showAndWait();
                
                if(option.get().equals(ButtonType.OK)){
                    statement = connect.createStatement();
                    statement.executeUpdate(sql);
                    
                    alert = new Alert(AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Vehicle successfully updated!");
                    alert.showAndWait();
                    
                    vehiclesShowListData();
                    vehicleClear();                  
                }
                
            }
            
        }catch(Exception e){e.printStackTrace();}
        
    }
    
    public void vehicleClear(){
        vehicles_licensePlate.setText("");
        vehicles_brand.setText("");
        vehicles_model.setText("");
        vehicles_year.setText("");
        vehicles_insurance.getSelectionModel().clearSelection();
        vehicles_price.setText("");
        vehicles_status.getSelectionModel().clearSelection();
        
        getData.path = "";
        vehicles_imageView.setImage(null);
        
    }
    
    public void vehicleDelete(){
        
        String sql = "DELETE FROM vehicle WHERE license_plate = '" + vehicles_licensePlate.getText() +"'";
        
        connect = database.ConnectDb();
        
        try{
            Alert alert;
            
            if(vehicles_licensePlate.getText().isEmpty() 
                   || vehicles_brand.getText().isEmpty()
                   || vehicles_model.getText().isEmpty()
                   || vehicles_year.getText().isEmpty()
                   || vehicles_insurance.getSelectionModel().getSelectedItem() == null
                   || vehicles_price.getText().isEmpty()
                   || vehicles_status.getSelectionModel().getSelectedItem() == null
                   || getData.path == null || getData.path.isEmpty()){
               
                alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Please fill all blank fields");
                alert.showAndWait();
               
            }else {
                alert = new Alert(AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to DELETE vehicle : License Plate (" + vehicles_licensePlate.getText() + ")?");
                Optional<ButtonType> option = alert.showAndWait();
                
                if(option.get().equals(ButtonType.OK)){
                    statement = connect.createStatement();
                    statement.executeUpdate(sql);
                    
                    alert = new Alert(AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Vehicle successfully deleted!");
                    alert.showAndWait();
                    
                    vehiclesShowListData();
                    vehicleClear();                  
                }
                
            }
            
        }catch(Exception e){e.printStackTrace();}
        
    }
    
    private String[] listStatus = {"Available", "Not Available"};
    public void vehicleStatusList(){
        
        List<String> listS = new ArrayList<>();
        
        for(String data : listStatus){
            listS.add(data);
        }
        
        ObservableList listData = FXCollections.observableArrayList(listS);
        vehicles_status.setItems(listData);
        
    }
    
    private String[] listInsurance = {"Liability", "Collision", "Comprehensive", "Full Coverage"};
    public void vehicleInsuranceList(){
        
        List<String> listS = new ArrayList<>();
        
        for(String data : listInsurance){
            listS.add(data);
        }
        
        ObservableList listData = FXCollections.observableArrayList(listS);
        vehicles_insurance.setItems(listData);
        
    }
    
    public void vehiclesImportImage(){
        FileChooser open = new FileChooser();
        open.setTitle("Open Image File");
        open.getExtensionFilters().add(new ExtensionFilter("Image Files", "*.jpg", "*.jpeg", "*.png"));
        
        File file = open.showOpenDialog(main_form.getScene().getWindow());
        
        if(file != null){
            
            getData.path = file.getAbsolutePath();
            
            image = new Image(file.toURI().toString(), 258, 148, false, true);
            vehicles_imageView.setImage(image);
        }
    }
    
    public ObservableList<vehicleData> vehiclesListData(){
        ObservableList<vehicleData> listData = FXCollections.observableArrayList();
        
        String sql = "SELECT * FROM vehicle";
        
        connect = database.ConnectDb();
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            vehicleData vehicleD;
            
            while(result.next()){
                vehicleD = new vehicleData( 
                        result.getInt("id"),
                        result.getString("brand"), 
                        result.getString("model"),
                        result.getInt("year"),
                        result.getString("license_plate"),
                        result.getString("status"),                        
                        result.getString("insurance"), 
                        result.getDouble("price"), 
                        result.getString("image"),
                        result.getDate("date"));
                
                listData.add(vehicleD);
            }
            
        }catch(Exception e){e.printStackTrace();}
        return listData;
    }
    
    private ObservableList<vehicleData> vehiclesList;
    public void vehiclesShowListData(){
        vehiclesList = vehiclesListData();
        
        vehicles_col_vehicleId.setCellValueFactory(new PropertyValueFactory<>("id"));
        vehicles_col_licensePlate.setCellValueFactory(new PropertyValueFactory<>("licensePlate"));
        vehicles_col_brand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        vehicles_col_model.setCellValueFactory(new PropertyValueFactory<>("model"));
        vehicles_col_year.setCellValueFactory(new PropertyValueFactory<>("year"));
        vehicles_col_insurance.setCellValueFactory(new PropertyValueFactory<>("insurance"));
        vehicles_col_price.setCellValueFactory(new PropertyValueFactory<>("price"));
        vehicles_col_status.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        vehicles_tableView.setItems(vehiclesList);
        
    }
    
    public void vehiclesSearch(){
        
        FilteredList<vehicleData> filter = new FilteredList<>(vehiclesList, e -> true);
       
            vehicles_search.textProperty().addListener((Observable, oldValue, newValue) ->{
            
                filter.setPredicate(predicateVehicleData -> {
                    if(newValue == null || newValue.isEmpty()){
                        return true;
                    }
                
                    String searchKey = newValue.toLowerCase();
                
                    if(predicateVehicleData.getLicensePlate().toLowerCase().contains(searchKey)){
                        return true;
                    }else if(predicateVehicleData.getId().toString().contains(searchKey)){
                        return true;
                    }else if(predicateVehicleData.getBrand().toLowerCase().contains(searchKey)){
                        return true;
                    }else if(predicateVehicleData.getModel().toLowerCase().contains(searchKey)){
                        return true;
                    }else if(predicateVehicleData.getYear().toString().contains(searchKey)){
                        return true;
                    }else if(predicateVehicleData.getPrice().toString().contains(searchKey)){
                        return true;
                    }else if(predicateVehicleData.getStatus().toLowerCase().contains(searchKey)){
                        return true;
                    }else if(predicateVehicleData.getInsurance().toLowerCase().contains(searchKey)){
                        return true;
                    }else return false;
                }); 
            }); 
            
        SortedList<vehicleData> sortList = new SortedList<>(filter);
        sortList.comparatorProperty().bind(vehicles_tableView.comparatorProperty());
        vehicles_tableView.setItems(sortList);
    }
    
//    public void vehiclesSearch() {
//        // Ensure vehiclesList is properly initialized
//        if (vehiclesList == null) {
//            vehiclesList = FXCollections.observableArrayList();
//        }
//
//        FilteredList<vehicleData> filter = new FilteredList<>(vehiclesList, e -> true);
//
//        vehicles_search.textProperty().addListener((Observable, oldValue, newValue) -> {
//            filter.setPredicate(predicateVehicleData -> {
//                if (newValue == null || newValue.isEmpty()) {
//                    return true; // Show all data if search field is empty
//                }
//
//                String searchKey = newValue.toLowerCase();
//
//                // Check each field for a match (with null checks)
//                if (predicateVehicleData.getLicensePlate() != null && predicateVehicleData.getLicensePlate().toLowerCase().contains(searchKey)) {
//                    return true;
//                } else if (predicateVehicleData.getId() != null && predicateVehicleData.getId().toString().contains(searchKey)) {
//                    return true;
//                } else if (predicateVehicleData.getBrand() != null && predicateVehicleData.getBrand().toLowerCase().contains(searchKey)) {
//                    return true;
//                } else if (predicateVehicleData.getModel() != null && predicateVehicleData.getModel().toLowerCase().contains(searchKey)) {
//                    return true;
//                } else if (predicateVehicleData.getYear() != null && predicateVehicleData.getYear().toString().contains(searchKey)) {
//                    return true;
//                } else if (predicateVehicleData.getPrice() != null && predicateVehicleData.getPrice().toString().contains(searchKey)) {
//                    return true;
//                } else if (predicateVehicleData.getStatus() != null && predicateVehicleData.getStatus().toLowerCase().contains(searchKey)) {
//                    return true;
//                } else if (predicateVehicleData.getInsurance() != null && predicateVehicleData.getInsurance().toLowerCase().contains(searchKey)) {
//                    return true;
//                } else {
//                    return false; // No match found
//                }
//            });
//        });
//
//        // Bind the filtered list to the TableView
//        SortedList<vehicleData> sortList = new SortedList<>(filter);
//        sortList.comparatorProperty().bind(vehicles_tableView.comparatorProperty());
//        vehicles_tableView.setItems(sortList);
//    }
    
    public void vehiclesSelect(){
        vehicleData vehicleD = vehicles_tableView.getSelectionModel().getSelectedItem();
        int num =  vehicles_tableView.getSelectionModel().getSelectedIndex();
        
        if((num - 1) < - 1){
            return;
        }
        
//        vehicles_id.setText(String.valueOf(vehicleD.getId()));
        vehicles_licensePlate.setText(vehicleD.getLicensePlate());
        vehicles_brand.setText(vehicleD.getBrand());
        vehicles_model.setText(vehicleD.getModel());
        vehicles_year.setText(String.valueOf(vehicleD.getYear()));
//        vehicles_status.setText(vehicleD.getStatus());
//        vehicles_insurance.setText(vehicleD.getInsurance());
        vehicles_price.setText(String.valueOf(vehicleD.getPrice()));
        
        getData.path = vehicleD.getImage();
        
        String uri = "file:" + vehicleD.getImage();
        
        image = new Image(uri, 248, 148, false, true);
        vehicles_imageView.setImage(image);
        
    }
    
    /*_________  VEHICLES METHODS END  _________*/
    
/*______________________________________________________________*/
    
    /*_________  RENTS METHODS  _________*/
    
    public void rentPay(){
        rentClientCin();
        
        
        String sql = "INSERT INTO client (full_name, cin, driver_license, phone, license_plate, brand, model, total, date_rented, date_return)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        connect = database.ConnectDb();
        
        try{
            Alert alert;
            
            if(rents_fullName.getText().isEmpty()
                    || rents_cin.getText().isEmpty()
                    || rents_driverLicense.getText().isEmpty()
                    || rents_phone.getText().isEmpty()
                    || rents_brand.getSelectionModel().getSelectedItem() == null
                    || rents_model.getSelectionModel().getSelectedItem() == null
                    || rents_licensePlate.getSelectionModel().getSelectedItem() == null
                    || totalP == 0 
                    || rents_amount.getText().isEmpty()){
                
                alert = new Alert(AlertType.ERROR);
                alert.setHeaderText(null);
                alert.setContentText("Something went wrong!");
                alert.showAndWait();
            }else{
                
                alert = new Alert(AlertType.CONFIRMATION);
                alert.setHeaderText(null);
                alert.setContentText("Are you sure?");
                Optional<ButtonType> option = alert.showAndWait();
                
                if(option.get().equals(ButtonType.OK)){
                    
                    prepare = connect.prepareStatement(sql);
                    prepare.setString(1, rents_fullName.getText());
                    prepare.setString(2, rents_cin.getText());
                    prepare.setString(3, rents_driverLicense.getText());
                    prepare.setString(4, rents_phone.getText());
                    prepare.setString(5, (String)rents_licensePlate.getSelectionModel().getSelectedItem());
                    prepare.setString(6, (String)rents_brand.getSelectionModel().getSelectedItem());
                    prepare.setString(7, (String)rents_model.getSelectionModel().getSelectedItem());
                    prepare.setString(8, String.valueOf(totalP));
                    prepare.setString(9, String.valueOf(rents_dateRented.getValue()));
                    prepare.setString(10, String.valueOf(rents_dateReturn.getValue()));

                    prepare.executeUpdate();
                    
                    
                    //SET THE STATUS OF VEHICLE TO NOT AVAILABLE
                    String updateVehicle = "UPDATE vehicle SET status = 'Not Available' WHERE license_plate = '"
                            + rents_licensePlate.getSelectionModel().getSelectedItem() + "'";
                    
                    statement = connect.createStatement();
                    statement.executeUpdate(updateVehicle);
                    
                    alert = new Alert(AlertType.INFORMATION);
                    alert.setHeaderText(null);
                    alert.setContentText("Vehicle is rented successfully!");
                    alert.showAndWait();
                    
                    rentShowListData();
                    rentClear();
                    
                }
            }
        }catch(Exception e){e.printStackTrace();} 
    }
    
    public void rentClear(){
        totalP = 0;
        amount = 0;
        balance = 0;
        rents_total.setText("0.00");
        rents_amount.setText("0.00");
        rents_balance.setText("0.00");
        rents_fullName.setText("");
        rents_cin.setText("");
        rents_driverLicense.setText("");
        rents_phone.setText("");
        rents_licensePlate.getSelectionModel().clearSelection();
        rents_brand.getSelectionModel().clearSelection();
        rents_model.getSelectionModel().clearSelection();
    }
    
    private String cin;
    public void rentClientCin(){
        String sql = "SELECT cin FROM client";
        
        connect = database.ConnectDb();
        
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            while(result.next()){
               cin = result.getString("cin");
            }
            
        }catch(Exception e){e.printStackTrace();}
    }
    
    private double amount;
    private double balance;
    public void rentAmount(){
        
        Alert alert;
        if(totalP == 0 || rents_amount.getText().isEmpty()){
            alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Invalid ");
            alert.showAndWait();
            
            rents_amount.setText("");
        }else{
            amount = Double.parseDouble(rents_amount.getText());
            
            if(amount >= totalP){
                balance = (amount - totalP);
                rents_balance.setText(String.valueOf(balance));
            }else{
                alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Invalid ");
                alert.showAndWait();
                
                rents_amount.setText("");
            }
        }
        
    }
    
    public ObservableList<vehicleData> rentListData(){
        
        ObservableList<vehicleData> listData = FXCollections.observableArrayList();
        
        String sql = "SELECT * FROM vehicle";
        
        connect = database.ConnectDb();
        
        try{
            
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            vehicleData vehicleD;
            
            while(result.next()){
                vehicleD = new vehicleData( 
                        result.getInt("id"),
                        result.getString("brand"), 
                        result.getString("model"),
                        result.getInt("year"),
                        result.getString("license_plate"),
                        result.getString("status"),                        
                        result.getString("insurance"), 
                        result.getDouble("price"), 
                        result.getString("image"),
                        result.getDate("date")
                );
                listData.add(vehicleD);
            }
            
        }catch(Exception e){e.printStackTrace();}
        return listData;
    }
    
    private int countDate;
    public void rentDate(){
        Alert alert;
        if(rents_brand.getSelectionModel().getSelectedItem() == null
                || rents_model.getSelectionModel().getSelectedItem() == null
                ||rents_licensePlate.getSelectionModel().getSelectedItem() == null ){
            alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Something went wrong!");
            alert.showAndWait();
            
            rents_dateRented.setValue(null);
            rents_dateReturn.setValue(null);
            
        }else{
            
            if(rents_dateReturn.getValue().isAfter(rents_dateRented.getValue())){
                //COUNT THE DAYS
                countDate = rents_dateReturn.getValue().compareTo(rents_dateRented.getValue());
            }else{
                alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Something went wrong!");
                alert.showAndWait();
                
                //Increase of 1 day once the user clicked the same day
                rents_dateReturn.setValue(rents_dateRented.getValue().plusDays(1));
            }
        }    
    }    
    
    private double totalP;
    public void rentDisplayTotal(){
        rentDate();
        double price = 0;
        
        String sql = "SELECT price, model FROM vehicle WHERE model = '"
                + rents_model.getSelectionModel().getSelectedItem() +"'";
        
        connect = database.ConnectDb();
        
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            if(result.next()){
                price = result.getDouble("price");
            }
            // price * the count day you want to use the car
            totalP = (price * countDate);
            
            //Display total
            rents_total.setText(String.valueOf(totalP));
            
            
        }catch(Exception e){e.printStackTrace();}
    }
    
    public void rentVehicleBrand(){
        
        String sql = "SELECT DISTINCT brand FROM vehicle WHERE status = 'Available'";
        
        connect = database.ConnectDb();
        
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            ObservableList listData = FXCollections.observableArrayList();
            
            while(result.next()){
                listData.add(result.getString("brand"));
            }
            
            rents_brand.setItems(listData);
            
            rentVehicleModel();
            
        }catch(Exception e){e.printStackTrace();}
        
    }
    
//    public void rentVehicleModel(){
//        
//        String sql = "SELECT DISTINCT * FROM vehicle WHERE brand = '" + rents_brand.getSelectionModel().getSelectedItem() + "'";
//        
//        connect = database.ConnectDb();
//        
//        try{
//            prepare = connect.prepareStatement(sql);
//            result = prepare.executeQuery();
//            
//            ObservableList listData = FXCollections.observableArrayList();
//            
//            while(result.next()){
//                listData.add(result.getString("model"));
//            }
//            
//            rents_model.setItems(listData);
//            
//            rentVehicleLicensePlate();
//            
//        }catch(Exception e){e.printStackTrace();}
//        
//    }
    
    public void rentVehicleModel() {
    String sql = "SELECT DISTINCT model FROM vehicle WHERE brand = ?";

    connect = database.ConnectDb(); // Ensure this method handles connection errors properly

    try {
        prepare = connect.prepareStatement(sql);
        prepare.setString(1, rents_brand.getSelectionModel().getSelectedItem()); // Prevents SQL Injection
        result = prepare.executeQuery();

        ObservableList<String> listData = FXCollections.observableArrayList();

        while (result.next()) {
            listData.add(result.getString("model"));
        }

        rents_model.setItems(listData);

        rentVehicleLicensePlate(); // Ensure this method is safe and optimized

    } catch (Exception e) {
        e.printStackTrace(); // Consider logging instead of printing
    } finally {
        // Close resources to prevent memory leaks
        try {
            if (result != null) result.close();
            if (prepare != null) prepare.close();
            if (connect != null) connect.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
    
    public void rentVehicleLicensePlate(){
        String sql = "SELECT * FROM vehicle WHERE model = '" + rents_model.getSelectionModel().getSelectedItem() + "'";
        
        
        connect = database.ConnectDb();
        
        try{
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            
            ObservableList listData = FXCollections.observableArrayList();
            
            while(result.next()){
                listData.add(result.getString("license_plate"));
            }
            
            rents_licensePlate.setItems(listData);
            
            
        }catch(Exception e){e.printStackTrace();}
        
    }
    
    private ObservableList<vehicleData> rentList;
    public void rentShowListData(){
        rentList = rentListData();
        
        rents_col_vehicleId.setCellValueFactory(new PropertyValueFactory<>("id"));
        rents_col_licensePlate.setCellValueFactory(new PropertyValueFactory<>("licensePlate"));
        rents_col_brand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        rents_col_model.setCellValueFactory(new PropertyValueFactory<>("model"));
        rents_col_year.setCellValueFactory(new PropertyValueFactory<>("year"));
        rents_col_insurance.setCellValueFactory(new PropertyValueFactory<>("insurance"));
        rents_col_price.setCellValueFactory(new PropertyValueFactory<>("price"));
        rents_col_status.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        rents_tableView.setItems(rentList);
        
    }
    
    /*_________  RENTS METHODS END  _________*/
    
/*______________________________________________________________*/
    
    /*_________  CLIENTS METHODS  _________*/
    
    public ObservableList<clientData> clientListData() {
        
        ObservableList<clientData> listData = FXCollections.observableArrayList();
        
        String sql = "SELECT * FROM client";

        connect = database.ConnectDb();
        
        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()) {
                clientData clientD = new clientData(
                    result.getInt("id"),
                    result.getString("full_name"),
                    result.getString("cin"),
                    result.getString("driver_license"),
                    result.getString("phone"),
                    result.getString("license_plate"),
                    result.getString("brand"),
                    result.getString("model"),
                    result.getDouble("total"),
                    result.getDate("date_rented"),
                    result.getDate("date_return")
                );
                listData.add(clientD);
            }   
        } catch (Exception e) {e.printStackTrace();}
        
         return listData;
    }
 
    private ObservableList<clientData> clientList;
    public void clientShowListData() {
        clientList = clientListData();
        
        clients_col_clientId.setCellValueFactory(new PropertyValueFactory<>("id"));
        clients_col_fullName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        clients_col_cin.setCellValueFactory(new PropertyValueFactory<>("cin"));
        clients_col_driversLicense.setCellValueFactory(new PropertyValueFactory<>("driverLicense"));
        clients_col_phone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        clients_col_licensePlate.setCellValueFactory(new PropertyValueFactory<>("licensePlate"));
        clients_col_brand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        clients_col_model.setCellValueFactory(new PropertyValueFactory<>("model"));
        clients_col_price.setCellValueFactory(new PropertyValueFactory<>("total"));
        clients_col_dateRented.setCellValueFactory(new PropertyValueFactory<>("dateRented"));
        clients_col_dateReturn.setCellValueFactory(new PropertyValueFactory<>("dateReturn"));

        clients_tableView.setItems(clientList);
    }
    
    /*_________  CLIENTS METHODS END  _________*/
    
/*______________________________________________________________*/
    
//    public void displayUserRole(){
//        String role = getData.userRole;
//        
//        //To make the first letter Uppercase
//        user_role.setText(role.substring(0, 1).toUpperCase() + role.substring(1));
//    }
    public void displayUserRole() {
        String role = getData.userRole;

        if (role != null && !role.isEmpty()) {
            user_role.setText(Character.toUpperCase(role.charAt(0)) + role.substring(1));
        } else {
            user_role.setText("Unknown"); // Fallback text for null/empty values
        }
    }

    
    public void displayUsername(){
        String user = getData.fullName;
        
        //To make the first letter Uppercase
        username.setText(user.substring(0, 1).toUpperCase() + user.substring(1));
    }
    
//    public void displayUsername(){
//        String user = getData.username;
//        
//        //To make the first letter Uppercase
//        username.setText(user.substring(0, 1).toUpperCase() + user.substring(1));
//    }
    
    private double xOffset = 0;
    private double yOffset = 0;
    public void logout(){
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Confirmation Message");
        alert.setHeaderText(null);
        alert.setContentText("Are you sure you want to logout?");
        Optional<ButtonType> option = alert.showAndWait();
        
        try {
            if(option.isPresent() && option.get().equals(ButtonType.OK)){
                //Hide dashboard form
                logoutBtn.getScene().getWindow().hide();
                
                //Link login form
                FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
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
        }catch(Exception e){e.printStackTrace();}
    }
    
    
    public void switchForm(ActionEvent event){
        if(event.getSource() == home_btn){
            home_form.setVisible(true);
            vehicles_form.setVisible(false);
            rents_form.setVisible(false);
            clients_form.setVisible(false);
            
            home_btn.setStyle("-fx-background-color:white; -fx-text-fill: #101720;");
            vehicles_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            rents_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            clients_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            
            //To update the home values once clicking the 'HOME' nav button
            homeAvailableVehicles();
            homeTotalIncome();
            homeTotalClients();
            homeClientChart();
            homeIncomeChart();

        }else if(event.getSource() == vehicles_btn){
            home_form.setVisible(false);
            vehicles_form.setVisible(true);
            rents_form.setVisible(false);
            clients_form.setVisible(false);

            home_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            vehicles_btn.setStyle("-fx-background-color:white; -fx-text-fill: #101720;");
            rents_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            clients_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            
            //To update the table once clicking the 'VEHICLES' nav button
            vehiclesShowListData();
            vehicleStatusList();
            vehicleInsuranceList();
            vehiclesSearch();


        }else if(event.getSource() == rents_btn){
            home_form.setVisible(false);
            vehicles_form.setVisible(false);
            rents_form.setVisible(true);
            clients_form.setVisible(false);

            home_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            vehicles_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            rents_btn.setStyle("-fx-background-color:white; -fx-text-fill: #101720;");
            clients_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            
            rentShowListData();
            rentVehicleBrand();
            rentVehicleModel();
            rentVehicleLicensePlate();
            
        }else if(event.getSource() == clients_btn){
            home_form.setVisible(false);
            vehicles_form.setVisible(false);
            rents_form.setVisible(false);
            clients_form.setVisible(true);

            home_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            vehicles_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            rents_btn.setStyle("-fx-background-color:#101720; -fx-text-fill: white;");
            clients_btn.setStyle("-fx-background-color:white; -fx-text-fill: #101720;");
            
            clientListData();
            clientShowListData();
        }
    }

    
/*______________________________________________________________*/   
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        displayUserRole();
        displayUsername();
        
        homeAvailableVehicles();
        homeTotalIncome();
        homeTotalClients();
        homeClientChart();
        homeIncomeChart();
        
        //To display the vehicles data on the table
        vehiclesShowListData();
        vehicleStatusList();
        vehicleInsuranceList();
        vehiclesSearch();
        
        rentShowListData();
        rentVehicleBrand();
        rentVehicleModel();
        rentVehicleLicensePlate();
        
        clientListData();
        clientShowListData();

    }
    
}
