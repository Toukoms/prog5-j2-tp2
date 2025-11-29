package com.tokiniaina.entity;

import java.math.BigDecimal;

/**
 * Represents a car that can be rented.
 */
public class Voiture extends AbstractLocationnable {

    private String brand;
    private String model;
    private int year;
    private String licensePlate;

    /**
     * Constructor for Voiture.
     *
     * @param id the unique identifier
     * @param name the name/description
     * @param dailyPrice the daily rental price
     * @param brand the car brand
     * @param model the car model
     * @param year the manufacturing year
     * @param licensePlate the license plate number
     */
    public Voiture(String id, String name, BigDecimal dailyPrice,
                   String brand, String model, int year, String licensePlate) {
        super(id, name, dailyPrice);
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
    }

    @Override
    public String getCategory() {
        return "VEHICLE";
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    @Override
    public String toString() {
        return String.format("Voiture{id='%s', name='%s', brand='%s', model='%s', "
                        + "year=%d, licensePlate='%s', dailyPrice=%s, available=%s}",
                id, name, brand, model, year, licensePlate, dailyPrice, available);
    }
}
