package com.tokiniaina.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Interface for all rentable items.
 * Defines the contract for items that can be rented.
 */
public interface Locationnable {

    /**
     * Get the unique identifier of the rentable item.
     *
     * @return the item ID
     */
    String getId();

    /**
     * Get the name/description of the rentable item.
     *
     * @return the item name
     */
    String getName();

    /**
     * Get the rental price per day.
     *
     * @return the daily rental price
     */
    BigDecimal getDailyPrice();

    /**
     * Check if the item is currently available for rent.
     *
     * @return true if available, false otherwise
     */
    boolean isAvailable();

    /**
     * Set the availability status of the item.
     *
     * @param available the availability status
     */
    void setAvailable(boolean available);

    /**
     * Calculate the total rental cost for a given period.
     *
     * @param startDate the start date of the rental
     * @param endDate the end date of the rental
     * @return the total rental cost
     */
    BigDecimal calculateRentalCost(LocalDate startDate, LocalDate endDate);

    /**
     * Get the category/type of the rentable item.
     *
     * @return the item category
     */
    String getCategory();
}
