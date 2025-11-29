package com.tokiniaina.entity;

import java.math.BigDecimal;

/**
 * Represents money/capital that can be rented (loan).
 */
public class Argent extends AbstractLocationnable {

    private BigDecimal amount;
    private String currency;
    private double interestRate;

    /**
     * Constructor for Argent.
     *
     * @param id the unique identifier
     * @param name the name/description
     * @param dailyPrice the daily rental price (interest)
     * @param amount the amount of money
     * @param currency the currency code
     * @param interestRate the interest rate percentage
     */
    public Argent(String id, String name, BigDecimal dailyPrice,
                  BigDecimal amount, String currency, double interestRate) {
        super(id, name, dailyPrice);
        this.amount = amount;
        this.currency = currency;
        this.interestRate = interestRate;
    }

    @Override
    public String getCategory() {
        return "FINANCIAL";
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public String toString() {
        return String.format("Argent{id='%s', name='%s', amount=%s %s, "
                        + "interestRate=%.2f%%, dailyPrice=%s, available=%s}",
                id, name, amount, currency, interestRate, dailyPrice, available);
    }
}
