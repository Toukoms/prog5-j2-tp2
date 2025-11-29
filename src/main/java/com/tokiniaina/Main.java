package com.tokiniaina;

import com.tokiniaina.controller.RentalController;
import com.tokiniaina.entity.Argent;
import com.tokiniaina.entity.Association;
import com.tokiniaina.entity.Entreprise;
import com.tokiniaina.entity.Locationnable;
import com.tokiniaina.entity.Maison;
import com.tokiniaina.entity.PC;
import com.tokiniaina.entity.Personnel;
import com.tokiniaina.entity.Velo;
import com.tokiniaina.entity.Voiture;
import com.tokiniaina.manager.RentalManager;
import com.tokiniaina.service.RentalService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main application class demonstrating the rental system.
 * This class showcases OOP principles including:
 * - Inheritance (abstract classes and concrete implementations)
 * - Interfaces (Locationnable)
 * - Polymorphism (working with different types through common interfaces)
 * - Abstraction (abstract Locationneur class)
 * - Error handling (custom exceptions)
 * - Logging (SLF4J/Logback)
 * - Layered architecture (Entity, Manager, Service, Controller)
 */
public class Main {

  private static final Logger logger = LoggerFactory.getLogger(Main.class);

  /**
   * Main entry point of the application.
   *
   * @param args command line arguments
   */
  public static void main(String[] args) {
    logger.info("=== Rental System Application Starting ===");

    // Initialize the application layers
    RentalManager rentalManager = new RentalManager();
    RentalService rentalService = new RentalService(rentalManager);
    RentalController controller = new RentalController(rentalService);

    try {
      demonstrateSystem(controller);
    } catch (Exception e) {
      logger.error("An error occurred during demonstration", e);
    }

    logger.info("=== Rental System Application Finished ===");
  }

  /**
   * Demonstrates the rental system functionality.
   *
   * @param controller the rental controller
   */
  private static void demonstrateSystem(RentalController controller) {
    printSection("Creating Locationneurs (Polymorphism & Inheritance)");

    // Create different types of locationneurs (demonstrates inheritance)
    Personnel john = new Personnel(
        "P001",
        "John",
        "Doe",
        "john.doe@email.com",
        "+1234567890",
        "ID123456");

    Entreprise techCorp = new Entreprise(
        "E001",
        "TechCorp Rentals",
        "contact@techcorp.com",
        "+0987654321",
        "REG789456",
        "Technology",
        150);

    Association ecoAssoc = new Association(
        "A001",
        "Eco-Mobility Association",
        "info@ecomobility.org",
        "+1122334455",
        "ASSOC456789",
        "Promote sustainable transportation",
        500,
        true);

    // Register locationneurs
    controller.registerLocationneur(john);
    controller.registerLocationneur(techCorp);
    controller.registerLocationneur(ecoAssoc);

    printSection("Creating Locationnable Items (Interface Implementation)");

    // Create different types of rentable items (demonstrates interface
    // implementation)
    Voiture car = new Voiture(
        "V001",
        "Tesla Model 3",
        new BigDecimal("120.00"),
        "Tesla",
        "Model 3",
        2023,
        "ABC-123");

    Maison house = new Maison(
        "M001",
        "Beach House",
        new BigDecimal("350.00"),
        "123 Ocean Drive",
        4,
        150.0);

    PC laptop = new PC(
        "PC001",
        "MacBook Pro 16",
        new BigDecimal("80.00"),
        "Apple M2 Pro",
        32,
        1024,
        "macOS");

    Velo bike = new Velo(
        "B001",
        "Mountain Bike Pro",
        new BigDecimal("25.00"),
        "Mountain",
        21,
        false);

    Argent loan = new Argent(
        "L001",
        "Business Loan",
        new BigDecimal("50.00"),
        new BigDecimal("10000.00"),
        "USD",
        5.5);

    // Register items with their owners
    controller.registerItem(car, john);
    controller.registerItem(house, john);
    controller.registerItem(laptop, techCorp);
    controller.registerItem(bike, ecoAssoc);
    controller.registerItem(loan, techCorp);

    printSection("Browsing Available Items (Polymorphism)");

    // Browse all available items
    List<Locationnable> availableItems = controller.browseAvailableItems();
    System.out.println("Total available items: " + availableItems.size());
    for (Locationnable item : availableItems) {
      System.out.printf("  - %s (%s) - $%s/day%n",
          item.getName(), item.getCategory(), item.getDailyPrice());
    }

    printSection("Browsing by Category");

    // Browse by category
    List<Locationnable> vehicles = controller.browseItemsByCategory("VEHICLE");
    System.out.println("Available vehicles: " + vehicles.size());
    vehicles.forEach(v -> System.out.println("  - " + v.getName()));

    printSection("Creating Rentals (Error Handling)");

    // Create some rentals
    LocalDate today = LocalDate.now();
    LocalDate nextWeek = today.plusDays(7);

    // Successful rental
    BigDecimal carRentalCost = controller.rentItem("V001", today, nextWeek);
    if (carRentalCost != null) {
      System.out.printf("Successfully rented car. Total cost: $%s%n", carRentalCost);
    }

    // Another successful rental
    BigDecimal laptopRentalCost = controller.rentItem("PC001", today, nextWeek);
    if (laptopRentalCost != null) {
      System.out.printf("Successfully rented laptop. Total cost: $%s%n",
          laptopRentalCost);
    }

    printSection("Attempting to Rent Unavailable Item (Exception Handling)");

    // Try to rent an already rented item (demonstrates error handling)
    BigDecimal failedRental = controller.rentItem("V001", today, nextWeek);
    if (failedRental == null) {
      System.out.println("Failed to rent car - it's already rented (as expected)");
    }

    printSection("Attempting Invalid Rental Period (Exception Handling)");

    // Try invalid rental period
    LocalDate pastDate = today.minusDays(5);
    BigDecimal invalidRental = controller.rentItem("B001", today, pastDate);
    if (invalidRental == null) {
      System.out.println("Failed to rent bike - invalid period (as expected)");
    }

    printSection("Returning Items");

    // Return a rented item
    boolean returned = controller.returnItem("V001");
    if (returned) {
      System.out.println("Successfully returned car");
    }

    printSection("Rental Statistics");

    // Display statistics
    String stats = controller.displayStatistics();
    System.out.println(stats);

    printSection("Demonstrating Abstraction - Tax Rates by Locationneur Type");

    // Show different tax rates (demonstrates abstract method implementation)
    System.out.printf("Personal tax rate: %.1f%%%n", john.getTaxRate());
    System.out.printf("Business tax rate: %.1f%%%n", techCorp.getTaxRate());
    System.out.printf("Association tax rate: %.1f%%%n", ecoAssoc.getTaxRate());

    printSection("Items by Locationneur");

    // Show items owned by each locationneur
    List<Locationnable> johnItems = controller.getLocationneurItems("P001");
    System.out.printf("John's items (%d):%n", johnItems.size());
    johnItems.forEach(item -> System.out.println("  - " + item.getName()));

    List<Locationnable> techCorpItems = controller.getLocationneurItems("E001");
    System.out.printf("TechCorp's items (%d):%n", techCorpItems.size());
    techCorpItems.forEach(item -> System.out.println("  - " + item.getName()));
  }

  /**
   * Prints a formatted section header.
   *
   * @param title the section title
   */
  private static void printSection(String title) {
    System.out.println();
    System.out.println("=".repeat(60));
    System.out.println(title);
    System.out.println("=".repeat(60));
  }
}