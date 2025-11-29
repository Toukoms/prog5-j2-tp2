package com.tokiniaina.entity;

import java.math.BigDecimal;

/**
 * Represents a computer that can be rented.
 */
public class PC extends AbstractLocationnable {

    private String processor;
    private int ramSizeGb;
    private int storageSizeGb;
    private String operatingSystem;

    /**
     * Constructor for PC.
     *
     * @param id the unique identifier
     * @param name the name/description
     * @param dailyPrice the daily rental price
     * @param processor the processor model
     * @param ramSizeGb the RAM size in GB
     * @param storageSizeGb the storage size in GB
     * @param operatingSystem the operating system
     */
    public PC(String id, String name, BigDecimal dailyPrice,
              String processor, int ramSizeGb, int storageSizeGb, String operatingSystem) {
        super(id, name, dailyPrice);
        this.processor = processor;
        this.ramSizeGb = ramSizeGb;
        this.storageSizeGb = storageSizeGb;
        this.operatingSystem = operatingSystem;
    }

    @Override
    public String getCategory() {
        return "ELECTRONICS";
    }

    public String getProcessor() {
        return processor;
    }

    public int getRamSizeGb() {
        return ramSizeGb;
    }

    public int getStorageSizeGb() {
        return storageSizeGb;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    @Override
    public String toString() {
        return String.format("PC{id='%s', name='%s', processor='%s', ram=%dGB, "
                        + "storage=%dGB, os='%s', dailyPrice=%s, available=%s}",
                id, name, processor, ramSizeGb, storageSizeGb,
                operatingSystem, dailyPrice, available);
    }
}
