package com.tokiniaina.entity;

/**
 * Represents a non-profit association that rents out items.
 */
public class Association extends Locationneur {

    private String registrationNumber;
    private String purpose;
    private int numberOfMembers;
    private boolean isCharitable;

    /**
     * Constructor for Association.
     *
     * @param id the unique identifier
     * @param name the association name
     * @param contactEmail the contact email
     * @param phoneNumber the phone number
     * @param registrationNumber the registration number
     * @param purpose the association's purpose
     * @param numberOfMembers the number of members
     * @param isCharitable whether the association is charitable
     */
    public Association(String id, String name, String contactEmail, String phoneNumber,
                       String registrationNumber, String purpose,
                       int numberOfMembers, boolean isCharitable) {
        super(id, name, contactEmail, phoneNumber);
        this.registrationNumber = registrationNumber;
        this.purpose = purpose;
        this.numberOfMembers = numberOfMembers;
        this.isCharitable = isCharitable;
    }

    @Override
    public String getType() {
        return "ASSOCIATION";
    }

    @Override
    public double getTaxRate() {
        return isCharitable ? 5.0 : 10.0; // Lower tax rate for charitable associations
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getPurpose() {
        return purpose;
    }

    public int getNumberOfMembers() {
        return numberOfMembers;
    }

    public boolean isCharitable() {
        return isCharitable;
    }

    @Override
    public String toString() {
        return String.format("Association{id='%s', name='%s', purpose='%s', "
                        + "members=%d, charitable=%s, itemsCount=%d}",
                id, name, purpose, numberOfMembers, isCharitable, ownedItems.size());
    }
}
