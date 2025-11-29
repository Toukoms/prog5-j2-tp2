package com.tokiniaina.exception;

import java.time.LocalDate;

/**
 * Exception thrown when a rental period is invalid.
 */
public class InvalidRentalPeriodException extends RentalException {

    private final LocalDate startDate;
    private final LocalDate endDate;

    /**
     * Constructs a new InvalidRentalPeriodException.
     *
     * @param startDate the start date
     * @param endDate the end date
     */
    public InvalidRentalPeriodException(LocalDate startDate, LocalDate endDate) {
        super(String.format("Invalid rental period: start date %s, end date %s",
                startDate, endDate));
        this.startDate = startDate;
        this.endDate = endDate;
    }

    /**
     * Constructs a new InvalidRentalPeriodException with a custom message.
     *
     * @param startDate the start date
     * @param endDate the end date
     * @param message the detail message
     */
    public InvalidRentalPeriodException(LocalDate startDate, LocalDate endDate, String message) {
        super(message);
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
}
