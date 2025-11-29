package com.tokiniaina.entity;

/**
 * Represents a business/company that rents out items.
 */
public class Entreprise extends Locationneur {

  private String companyRegistrationNumber;
  private String industry;
  private int numberOfEmployees;

  /**
   * Constructor for Entreprise.
   *
   * @param id                        the unique identifier
   * @param name                      the company name
   * @param contactEmail              the contact email
   * @param phoneNumber               the phone number
   * @param companyRegistrationNumber the company registration number
   * @param industry                  the industry sector
   * @param numberOfEmployees         the number of employees
   */
  public Entreprise(String id, String name, String contactEmail, String phoneNumber,
      String companyRegistrationNumber, String industry, int numberOfEmployees) {
    super(id, name, contactEmail, phoneNumber);
    this.companyRegistrationNumber = companyRegistrationNumber;
    this.industry = industry;
    this.numberOfEmployees = numberOfEmployees;
  }

  @Override
  public String getType() {
    return "BUSINESS";
  }

  @Override
  public double getTaxRate() {
    return 25.0;
  }

  public String getCompanyRegistrationNumber() {
    return companyRegistrationNumber;
  }

  public String getIndustry() {
    return industry;
  }

  public int getNumberOfEmployees() {
    return numberOfEmployees;
  }

  @Override
  public String toString() {
    return String.format("Entreprise{id='%s', name='%s', industry='%s', "
        + "employees=%d, itemsCount=%d}",
        id, name, industry, numberOfEmployees, ownedItems.size());
  }
}
