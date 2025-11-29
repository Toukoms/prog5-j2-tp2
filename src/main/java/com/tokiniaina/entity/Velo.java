package com.tokiniaina.entity;

import java.math.BigDecimal;

/**
 * Represents a bicycle that can be rented.
 */
public class Velo extends AbstractLocationnable {

    private String type;
    private int numberOfGears;
    private boolean isElectric;

    /**
     * Constructor for Velo.
     *
     * @param id the unique identifier
     * @param name the name/description
     * @param dailyPrice the daily rental price
     * @param type the bicycle type (mountain, road, city, etc.)
     * @param numberOfGears the number of gears
     * @param isElectric whether the bike is electric
     */
    public Velo(String id, String name, BigDecimal dailyPrice,
                String type, int numberOfGears, boolean isElectric) {
        super(id, name, dailyPrice);
        this.type = type;
        this.numberOfGears = numberOfGears;
        this.isElectric = isElectric;
    }

    @Override
    public String getCategory() {
        return "VEHICLE";
    }

    public String getType() {
        return type;
    }

    public int getNumberOfGears() {
        return numberOfGears;
    }

    public boolean isElectric() {
        return isElectric;
    }

    @Override
    public String toString() {
        return String.format("Velo{id='%s', name='%s', type='%s', gears=%d, "
                        + "electric=%s, dailyPrice=%s, available=%s}",
                id, name, type, numberOfGears, isElectric, dailyPrice, available);
    }
}
