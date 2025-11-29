package com.tokiniaina.entity;

/**
 * Represents an individual person who rents out items.
 */
public class Personnel extends Locationneur {

    private String firstName;
    private String lastName;
    private String idCardNumber;

    /**
     * Constructor for Personnel.
     *
     * @param id the unique identifier
     * @param firstName the first name
     * @param lastName the last name
     * @param contactEmail the contact email
     * @param phoneNumber the phone number
     * @param idCardNumber the ID card number
     */
    public Personnel(String id, String firstName, String lastName,
                     String contactEmail, String phoneNumber, String idCardNumber) {
        super(id, firstName + " " + lastName, contactEmail, phoneNumber);
        this.firstName = firstName;
        this.lastName = lastName;
        this.idCardNumber = idCardNumber;
    }

    @Override
    public String getType() {
        return "PERSONAL";
    }

    @Override
    public double getTaxRate() {
        return 15.0; // 15% tax rate for individuals
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getIdCardNumber() {
        return idCardNumber;
    }

    @Override
    public String toString() {
        return String.format("Personnel{id='%s', name='%s %s', email='%s', "
                        + "phone='%s', itemsCount=%d}",
                id, firstName, lastName, contactEmail, phoneNumber, ownedItems.size());
    }
}
