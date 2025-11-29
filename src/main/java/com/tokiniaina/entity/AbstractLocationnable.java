package com.tokiniaina.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * Abstract base class for all rentable items.
 * Provides common implementation for the Locationnable interface.
 */
public abstract class AbstractLocationnable implements Locationnable {

    protected String id;
    protected String name;
    protected BigDecimal dailyPrice;
    protected boolean available;

    /**
     * Constructor for AbstractLocationnable.
     *
     * @param id the unique identifier
     * @param name the name of the item
     * @param dailyPrice the daily rental price
     */
    public AbstractLocationnable(String id, String name, BigDecimal dailyPrice) {
        this.id = Objects.requireNonNull(id, "ID cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.dailyPrice = Objects.requireNonNull(dailyPrice, "Daily price cannot be null");
        this.available = true;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public BigDecimal getDailyPrice() {
        return dailyPrice;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public BigDecimal calculateRentalCost(LocalDate startDate, LocalDate endDate) {
        Objects.requireNonNull(startDate, "Start date cannot be null");
        Objects.requireNonNull(endDate, "End date cannot be null");

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }

        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        return dailyPrice.multiply(BigDecimal.valueOf(days));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AbstractLocationnable that = (AbstractLocationnable) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("%s{id='%s', name='%s', dailyPrice=%s, available=%s}",
                getClass().getSimpleName(), id, name, dailyPrice, available);
    }
}
