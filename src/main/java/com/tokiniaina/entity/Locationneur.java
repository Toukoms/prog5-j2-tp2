package com.tokiniaina.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Abstract base class for all rental providers (locators).
 * A Locationneur owns and rents out Locationnable items.
 */
public abstract class Locationneur {

  protected String id;
  protected String name;
  protected String contactEmail;
  protected String phoneNumber;
  protected List<Locationnable> ownedItems;

  /**
   * Constructor for Locationneur.
   *
   * @param id           the unique identifier
   * @param name         the name of the locator
   * @param contactEmail the contact email
   * @param phoneNumber  the phone number
   */
  public Locationneur(String id, String name, String contactEmail, String phoneNumber) {
    this.id = Objects.requireNonNull(id, "ID cannot be null");
    this.name = Objects.requireNonNull(name, "Name cannot be null");
    this.contactEmail = contactEmail;
    this.phoneNumber = phoneNumber;
    this.ownedItems = new ArrayList<>();
  }

  /**
   * Get the type of locator (e.g., PERSONAL, BUSINESS, ASSOCIATION).
   *
   * @return the locator type
   */
  public abstract String getType();

  /**
   * Get the tax rate applicable to this locator.
   *
   * @return the tax rate as a percentage
   */
  public abstract double getTaxRate();

  /**
   * Add an item to the locator's inventory.
   *
   * @param item the item to add
   */
  public void addItem(Locationnable item) {
    Objects.requireNonNull(item, "Item cannot be null");
    if (!ownedItems.contains(item)) {
      ownedItems.add(item);
    }
  }

  /**
   * Remove an item from the locator's inventory.
   *
   * @param item the item to remove
   * @return true if the item was removed, false otherwise
   */
  public boolean removeItem(Locationnable item) {
    return ownedItems.remove(item);
  }

  /**
   * Get all items owned by this locator.
   *
   * @return an unmodifiable list of owned items
   */
  public List<Locationnable> getOwnedItems() {
    return Collections.unmodifiableList(ownedItems);
  }

  /**
   * Get all available items for rent.
   *
   * @return a list of available items
   */
  public List<Locationnable> getAvailableItems() {
    return ownedItems.stream()
        .filter(Locationnable::isAvailable)
        .toList();
  }

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getContactEmail() {
    return contactEmail;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setContactEmail(String contactEmail) {
    this.contactEmail = contactEmail;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Locationneur that = (Locationneur) o;
    return Objects.equals(id, that.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  @Override
  public String toString() {
    return String.format("%s{id='%s', name='%s', type='%s', itemsCount=%d}",
        getClass().getSimpleName(), id, name, getType(), ownedItems.size());
  }
}
