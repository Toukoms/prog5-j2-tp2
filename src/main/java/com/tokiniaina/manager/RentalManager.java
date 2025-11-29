package com.tokiniaina.manager;

import com.tokiniaina.entity.Locationnable;
import com.tokiniaina.entity.Locationneur;
import com.tokiniaina.exception.ItemNotAvailableException;
import com.tokiniaina.exception.ItemNotFoundException;
import com.tokiniaina.exception.InvalidRentalPeriodException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Manager class for handling rental business logic.
 */
public class RentalManager {

    private static final Logger logger = LoggerFactory.getLogger(RentalManager.class);

    private final Map<String, Locationnable> itemsRegistry;
    private final Map<String, Locationneur> locationneursRegistry;

    /**
     * Constructor for RentalManager.
     */
    public RentalManager() {
        this.itemsRegistry = new HashMap<>();
        this.locationneursRegistry = new HashMap<>();
        logger.info("RentalManager initialized");
    }

    /**
     * Register a new locationneur in the system.
     *
     * @param locationneur the locationneur to register
     */
    public void registerLocationneur(Locationneur locationneur) {
        if (locationneur == null) {
            logger.error("Attempted to register null locationneur");
            throw new IllegalArgumentException("Locationneur cannot be null");
        }

        locationneursRegistry.put(locationneur.getId(), locationneur);
        logger.info("Registered locationneur: {} ({})", locationneur.getName(),
                locationneur.getType());

        // Register all items owned by this locationneur
        for (Locationnable item : locationneur.getOwnedItems()) {
            registerItem(item);
        }
    }

    /**
     * Register a new item in the system.
     *
     * @param item the item to register
     */
    public void registerItem(Locationnable item) {
        if (item == null) {
            logger.error("Attempted to register null item");
            throw new IllegalArgumentException("Item cannot be null");
        }

        itemsRegistry.put(item.getId(), item);
        logger.info("Registered item: {} ({}) - Daily price: {}",
                item.getName(), item.getCategory(), item.getDailyPrice());
    }

    /**
     * Find an item by its ID.
     *
     * @param itemId the item ID
     * @return an Optional containing the item if found
     */
    public Optional<Locationnable> findItemById(String itemId) {
        return Optional.ofNullable(itemsRegistry.get(itemId));
    }

    /**
     * Find a locationneur by ID.
     *
     * @param locationneurId the locationneur ID
     * @return an Optional containing the locationneur if found
     */
    public Optional<Locationneur> findLocationneurById(String locationneurId) {
        return Optional.ofNullable(locationneursRegistry.get(locationneurId));
    }

    /**
     * Get all available items for rent.
     *
     * @return a list of available items
     */
    public List<Locationnable> getAvailableItems() {
        return itemsRegistry.values().stream()
                .filter(Locationnable::isAvailable)
                .toList();
    }

    /**
     * Get all items by category.
     *
     * @param category the category to filter by
     * @return a list of items in the specified category
     */
    public List<Locationnable> getItemsByCategory(String category) {
        return itemsRegistry.values().stream()
                .filter(item -> item.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    /**
     * Calculate rental cost with tax.
     *
     * @param item the item to rent
     * @param locationneur the locationneur who owns the item
     * @param startDate the rental start date
     * @param endDate the rental end date
     * @return the total cost including tax
     * @throws InvalidRentalPeriodException if the rental period is invalid
     */
    public BigDecimal calculateRentalCostWithTax(Locationnable item,
                                                  Locationneur locationneur,
                                                  LocalDate startDate,
                                                  LocalDate endDate)
            throws InvalidRentalPeriodException {

        if (endDate.isBefore(startDate)) {
            logger.error("Invalid rental period: start={}, end={}", startDate, endDate);
            throw new InvalidRentalPeriodException(startDate, endDate,
                    "End date must be after or equal to start date");
        }

        BigDecimal baseCost = item.calculateRentalCost(startDate, endDate);
        double taxRate = locationneur.getTaxRate();
        BigDecimal taxAmount = baseCost.multiply(
                BigDecimal.valueOf(taxRate / 100.0));
        BigDecimal totalCost = baseCost.add(taxAmount);

        logger.debug("Rental cost calculated: base={}, tax={}% ({}), total={}",
                baseCost, taxRate, taxAmount, totalCost);

        return totalCost;
    }

    /**
     * Rent an item.
     *
     * @param itemId the ID of the item to rent
     * @param startDate the rental start date
     * @param endDate the rental end date
     * @throws ItemNotFoundException if the item is not found
     * @throws ItemNotAvailableException if the item is not available
     * @throws InvalidRentalPeriodException if the rental period is invalid
     */
    public void rentItem(String itemId, LocalDate startDate, LocalDate endDate)
            throws ItemNotFoundException, ItemNotAvailableException,
            InvalidRentalPeriodException {

        Locationnable item = findItemById(itemId)
                .orElseThrow(() -> {
                    logger.error("Item not found: {}", itemId);
                    return new ItemNotFoundException(itemId);
                });

        if (!item.isAvailable()) {
            logger.warn("Attempted to rent unavailable item: {}", itemId);
            throw new ItemNotAvailableException(itemId);
        }

        if (endDate.isBefore(startDate)) {
            logger.error("Invalid rental period for item {}: start={}, end={}",
                    itemId, startDate, endDate);
            throw new InvalidRentalPeriodException(startDate, endDate);
        }

        item.setAvailable(false);
        logger.info("Item rented: {} from {} to {}", item.getName(), startDate, endDate);
    }

    /**
     * Return a rented item.
     *
     * @param itemId the ID of the item to return
     * @throws ItemNotFoundException if the item is not found
     */
    public void returnItem(String itemId) throws ItemNotFoundException {
        Locationnable item = findItemById(itemId)
                .orElseThrow(() -> {
                    logger.error("Item not found: {}", itemId);
                    return new ItemNotFoundException(itemId);
                });

        item.setAvailable(true);
        logger.info("Item returned: {}", item.getName());
    }

    /**
     * Get all registered items.
     *
     * @return a list of all items
     */
    public List<Locationnable> getAllItems() {
        return new ArrayList<>(itemsRegistry.values());
    }

    /**
     * Get all registered locationneurs.
     *
     * @return a list of all locationneurs
     */
    public List<Locationneur> getAllLocationneurs() {
        return new ArrayList<>(locationneursRegistry.values());
    }
}
