package ybvrs;

import java.util.Date;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;


public class clientData {
    private final SimpleIntegerProperty id;
    private final SimpleStringProperty fullName;
    private final SimpleStringProperty cin;
    private final SimpleStringProperty driverLicense;
    private final SimpleStringProperty phone;
    private final SimpleStringProperty licensePlate;
    private final SimpleStringProperty brand;
    private final SimpleStringProperty model;
    private final SimpleDoubleProperty total;
    private final SimpleObjectProperty<Date> dateRented;
    private final SimpleObjectProperty<Date> dateReturn;

    public clientData(Integer id, String fullName, String cin, String driverLicense, String phone,
                  String licensePlate, String brand, String model, Double total,
                  Date dateRented, Date dateReturn) {
        this.id = new SimpleIntegerProperty(id);
        this.fullName = new SimpleStringProperty(fullName);
        this.cin = new SimpleStringProperty(cin);
        this.driverLicense = new SimpleStringProperty(driverLicense);
        this.phone = new SimpleStringProperty(phone);
        this.licensePlate = new SimpleStringProperty(licensePlate);
        this.brand = new SimpleStringProperty(brand);
        this.model = new SimpleStringProperty(model);
        this.total = new SimpleDoubleProperty(total);
        this.dateRented = new SimpleObjectProperty<>(dateRented);
        this.dateReturn = new SimpleObjectProperty<>(dateReturn);
    }

    // Getters
    public int getId() { return id.get(); }
    public String getFullName() { return fullName.get(); }
    public String getCin() { return cin.get(); }
    public String getDriverLicense() { return driverLicense.get(); }
    public String getPhone() { return phone.get(); }
    public String getLicensePlate() { return licensePlate.get(); }
    public String getBrand() { return brand.get(); }
    public String getModel() { return model.get(); }
    public double getTotal() { return total.get(); }
    public Date getDateRented() { return dateRented.get(); }
    public Date getDateReturn() { return dateReturn.get(); }
}

