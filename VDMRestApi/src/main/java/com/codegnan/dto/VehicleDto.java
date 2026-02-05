package com.codegnan.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class VehicleDto {

    private Integer vehicleId;

    @NotNull(message = "Vehicle number cannot be null")
    private String vehicleNumber;

    @Size(min = 2, max = 20, message = "Brand must be 2 to 20 characters")
    private String brand;

    @NotNull(message = "Model cannot be null")
    private String model;

    @NotNull(message = "Year cannot be null")
    private Integer year;

    @NotNull(message = "Price cannot be null")
    private Double price;

    public VehicleDto() {}

    public Integer getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Integer vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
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

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
