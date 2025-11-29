package com.tokiniaina.service;

import com.tokiniaina.entity.Locationnable;
import com.tokiniaina.entity.Locationneur;
import com.tokiniaina.exception.ItemNotAvailableException;
import com.tokiniaina.exception.ItemNotFoundException;
import com.tokiniaina.exception.InvalidRentalPeriodException;
import com.tokiniaina.exception.RentalException;
import com.tokiniaina.manager.RentalManager;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service layer for rental operations.
 * Provides high-level business operations and orchestration.
 */
public class RentalService {

    private static final Logger logger = LoggerFactory.getLogger(RentalService.class);

    private final RentalManager rentalManager;

    /**
     * Constructor for RentalService.
     *
     * @param rentalManager the rental manager instance
     */
    public RentalService(RentalManager rentalManager) {
        this.rentalManager = rentalManager;
        logger.info("RentalService initialized");
    }

    /**
     * Add a new locationneur to the system.
     *
     * @param locationneur the locationneur to add
     */
    public void addLocationneur(Locationneur locationneur) {
        try {
            rentalManager.registerLocationneur(locationneur);
            logger.info("Successfully added locationneur: {}", locationneur.getName());
        } catch (Exception e) {
            logger.error("Error adding locationneur: {}", locationneur.getName(), e);
            throw e;
        }
    }

    /**
     * Add a new item to the system.
     *
     * @param item the item to add
     * @param locationneur the owner of the item
     */
    public void addItem(Locationnable item, Locationneur locationneur) {
        try {
            locationneur.addItem(item);
            rentalManager.registerItem(item);
            logger.info("Successfully added item: {} to locationneur: {}",
                    item.getName(), locationneur.getName());
        } catch (Exception e) {
            logger.error("Error adding item: {} to locationneur: {}",
                    item.getName(), locationneur.getName(), e);
            throw e;
        }
    }

    /**
     * Search for available items by category.
     *
     * @param category the category to search for
     * @return a list of available items in the category
     */
    public List<Locationnable> searchAvailableItemsByCategory(String category) {
        logger.debug("Searching for available items in category: {}", category);
        return rentalManager.getItemsByCategory(category).stream()
                .filter(Locationnable::isAvailable)
                .toList();
    }

    /**
     * Get all available items for rent.
     *
     * @return a list of all available items
     */
    public List<Locationnable> getAllAvailableItems() {
        logger.debug("Retrieving all available items");
        return rentalManager.getAvailableItems();
    }

    /**
     * Create a rental transaction.
     *
     * @param itemId the ID of the item to rent
     * @param startDate the rental start date
     * @param endDate the rental end date
     * @return the total rental cost
     * @throws RentalException if there is any error during the rental process
     */
    public BigDecimal createRental(String itemId, LocalDate startDate, LocalDate endDate)
            throws RentalException {

        logger.info("Creating rental for item: {} from {} to {}", itemId, startDate, endDate);

        try {
            // Find the item
            Locationnable item = rentalManager.findItemById(itemId)
                    .orElseThrow(() -> new ItemNotFoundException(itemId));

            // Find the owner
            Locationneur owner = findOwnerOfItem(item);
            if (owner == null) {
                logger.error("No owner found for item: {}", itemId);
                throw new RentalException("Item has no registered owner");
            }

            // Calculate cost
            BigDecimal totalCost = rentalManager.calculateRentalCostWithTax(
                    item, owner, startDate, endDate);

            // Perform the rental
            rentalManager.rentItem(itemId, startDate, endDate);

            logger.info("Rental created successfully. Total cost: {}", totalCost);
            return totalCost;

        } catch (ItemNotFoundException | ItemNotAvailableException
                 | InvalidRentalPeriodException e) {
            logger.error("Error creating rental for item: {}", itemId, e);
            throw e;
        }
    }

    /**
     * Return a rented item.
     *
     * @param itemId the ID of the item to return
     * @throws RentalException if there is any error during the return process
     */
    public void returnRental(String itemId) throws RentalException {
        logger.info("Processing return for item: {}", itemId);

        try {
            rentalManager.returnItem(itemId);
            logger.info("Item returned successfully: {}", itemId);
        } catch (ItemNotFoundException e) {
            logger.error("Error returning item: {}", itemId, e);
            throw e;
        }
    }

    /**
     * Get rental statistics.
     *
     * @return a formatted string with rental statistics
     */
    public String getRentalStatistics() {
        List<Locationnable> allItems = rentalManager.getAllItems();
        long totalItems = allItems.size();
        long availableItems = allItems.stream()
                .filter(Locationnable::isAvailable)
                .count();
        long rentedItems = totalItems - availableItems;
        long totalLocationneurs = rentalManager.getAllLocationneurs().size();

        String stats = String.format(
                "Rental Statistics:\n"
                        + "  Total Items: %d\n"
                        + "  Available: %d\n"
                        + "  Currently Rented: %d\n"
                        + "  Total Locationneurs: %d",
                totalItems, availableItems, rentedItems, totalLocationneurs);

        logger.debug("Generated rental statistics");
        return stats;
    }

    /**
     * Find the owner of a given item.
     *
     * @param item the item to find the owner for
     * @return the owner locationneur, or null if not found
     */
    private Locationneur findOwnerOfItem(Locationnable item) {
        return rentalManager.getAllLocationneurs().stream()
                .filter(locationneur -> locationneur.getOwnedItems().contains(item))
                .findFirst()
                .orElse(null);
    }

    /**
     * Get all items owned by a specific locationneur.
     *
     * @param locationneurId the ID of the locationneur
     * @return a list of items owned by the locationneur
     * @throws RentalException if the locationneur is not found
     */
    public List<Locationnable> getItemsByLocationneur(String locationneurId)
            throws RentalException {
        Locationneur locationneur = rentalManager.findLocationneurById(locationneurId)
                .orElseThrow(() -> new RentalException(
                        "Locationneur not found: " + locationneurId));

        return locationneur.getOwnedItems();
    }
}
