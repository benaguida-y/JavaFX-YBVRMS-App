package ybvrs;

import java.util.Date;


public class vehicleData {
    private Integer id;
    private String brand;
    private String model;
    private Integer year;
    private String licensePlate;
    private String status;
    private String insurance;
    private Double price;
    private Date date;
    private String image;
    
    public vehicleData(Integer id, String brand, String model, Integer year, String licensePlate, String status, String insurance, Double price, String image, Date date){
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
        this.status = status;
        this.insurance = insurance;
        this.price = price;
        this.date = date;
        this.image = image;
    }

    public Integer getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInsurance() {
        return insurance;
    }

    public void setInsurance(String insurance) {
        this.insurance = insurance;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
    
    public String getImage(){
        return image;
    }
    
    
}
