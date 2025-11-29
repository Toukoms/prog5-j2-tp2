package com.tokiniaina.controller;

import com.tokiniaina.entity.Locationnable;
import com.tokiniaina.entity.Locationneur;
import com.tokiniaina.exception.RentalException;
import com.tokiniaina.service.RentalService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Controller layer for handling rental operations.
 * Acts as the entry point for user interactions with the rental system.
 */
public class RentalController {

    private static final Logger logger = LoggerFactory.getLogger(RentalController.class);

    private final RentalService rentalService;

    /**
     * Constructor for RentalController.
     *
     * @param rentalService the rental service instance
     */
    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
        logger.info("RentalController initialized");
    }

    /**
     * Register a new locationneur.
     *
     * @param locationneur the locationneur to register
     * @return true if successful, false otherwise
     */
    public boolean registerLocationneur(Locationneur locationneur) {
        try {
            rentalService.addLocationneur(locationneur);
            logger.info("Locationneur registered via controller: {}", locationneur.getName());
            return true;
        } catch (Exception e) {
            logger.error("Failed to register locationneur: {}", locationneur.getName(), e);
            return false;
        }
    }

    /**
     * Register a new item.
     *
     * @param item the item to register
     * @param locationneur the owner of the item
     * @return true if successful, false otherwise
     */
    public boolean registerItem(Locationnable item, Locationneur locationneur) {
        try {
            rentalService.addItem(item, locationneur);
            logger.info("Item registered via controller: {}", item.getName());
            return true;
        } catch (Exception e) {
            logger.error("Failed to register item: {}", item.getName(), e);
            return false;
        }
    }

    /**
     * Browse available items by category.
     *
     * @param category the category to browse
     * @return a list of available items
     */
    public List<Locationnable> browseItemsByCategory(String category) {
        logger.debug("Controller: Browsing items by category: {}", category);
        try {
            return rentalService.searchAvailableItemsByCategory(category);
        } catch (Exception e) {
            logger.error("Error browsing items by category: {}", category, e);
            return List.of();
        }
    }

    /**
     * Browse all available items.
     *
     * @return a list of all available items
     */
    public List<Locationnable> browseAvailableItems() {
        logger.debug("Controller: Browsing all available items");
        try {
            return rentalService.getAllAvailableItems();
        } catch (Exception e) {
            logger.error("Error browsing available items", e);
            return List.of();
        }
    }

    /**
     * Rent an item.
     *
     * @param itemId the ID of the item to rent
     * @param startDate the rental start date
     * @param endDate the rental end date
     * @return the rental cost if successful, null otherwise
     */
    public BigDecimal rentItem(String itemId, LocalDate startDate, LocalDate endDate) {
        logger.info("Controller: Attempting to rent item: {}", itemId);
        try {
            BigDecimal cost = rentalService.createRental(itemId, startDate, endDate);
            logger.info("Rental successful via controller. Cost: {}", cost);
            return cost;
        } catch (RentalException e) {
            logger.error("Rental failed via controller: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * Return a rented item.
     *
     * @param itemId the ID of the item to return
     * @return true if successful, false otherwise
     */
    public boolean returnItem(String itemId) {
        logger.info("Controller: Attempting to return item: {}", itemId);
        try {
            rentalService.returnRental(itemId);
            logger.info("Return successful via controller for item: {}", itemId);
            return true;
        } catch (RentalException e) {
            logger.error("Return failed via controller: {}", e.getMessage(), e);
            return false;
        }
    }

    /**
     * Display rental statistics.
     *
     * @return formatted statistics string
     */
    public String displayStatistics() {
        logger.debug("Controller: Retrieving rental statistics");
        try {
            return rentalService.getRentalStatistics();
        } catch (Exception e) {
            logger.error("Error retrieving statistics", e);
            return "Error retrieving statistics";
        }
    }

    /**
     * Get items owned by a specific locationneur.
     *
     * @param locationneurId the ID of the locationneur
     * @return a list of owned items, or empty list if error occurs
     */
    public List<Locationnable> getLocationneurItems(String locationneurId) {
        logger.debug("Controller: Retrieving items for locationneur: {}", locationneurId);
        try {
            return rentalService.getItemsByLocationneur(locationneurId);
        } catch (RentalException e) {
            logger.error("Error retrieving items for locationneur: {}", locationneurId, e);
            return List.of();
        }
    }
}
