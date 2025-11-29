package com.tokiniaina.entity;

import java.math.BigDecimal;

/**
 * Represents a house that can be rented.
 */
public class Maison extends AbstractLocationnable {

    private String address;
    private int numberOfRooms;
    private double surfaceArea;

    /**
     * Constructor for Maison.
     *
     * @param id the unique identifier
     * @param name the name/description
     * @param dailyPrice the daily rental price
     * @param address the house address
     * @param numberOfRooms the number of rooms
     * @param surfaceArea the surface area in square meters
     */
    public Maison(String id, String name, BigDecimal dailyPrice,
                  String address, int numberOfRooms, double surfaceArea) {
        super(id, name, dailyPrice);
        this.address = address;
        this.numberOfRooms = numberOfRooms;
        this.surfaceArea = surfaceArea;
    }

    @Override
    public String getCategory() {
        return "PROPERTY";
    }

    public String getAddress() {
        return address;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    @Override
    public String toString() {
        return String.format("Maison{id='%s', name='%s', address='%s', "
                        + "numberOfRooms=%d, surfaceArea=%.2f, dailyPrice=%s, available=%s}",
                id, name, address, numberOfRooms, surfaceArea, dailyPrice, available);
    }
}
