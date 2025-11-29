package com.tokiniaina.exception;

/**
 * Exception thrown when attempting to rent an item that is not available.
 */
public class ItemNotAvailableException extends RentalException {

    private final String itemId;

    /**
     * Constructs a new ItemNotAvailableException.
     *
     * @param itemId the ID of the unavailable item
     */
    public ItemNotAvailableException(String itemId) {
        super(String.format("Item with ID '%s' is not available for rental", itemId));
        this.itemId = itemId;
    }

    /**
     * Constructs a new ItemNotAvailableException with a custom message.
     *
     * @param itemId the ID of the unavailable item
     * @param message the detail message
     */
    public ItemNotAvailableException(String itemId, String message) {
        super(message);
        this.itemId = itemId;
    }

    public String getItemId() {
        return itemId;
    }
}
