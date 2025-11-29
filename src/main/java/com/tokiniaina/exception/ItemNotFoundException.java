package com.tokiniaina.exception;

/**
 * Exception thrown when an item is not found in the system.
 */
public class ItemNotFoundException extends RentalException {

    private final String itemId;

    /**
     * Constructs a new ItemNotFoundException.
     *
     * @param itemId the ID of the item that was not found
     */
    public ItemNotFoundException(String itemId) {
        super(String.format("Item with ID '%s' was not found", itemId));
        this.itemId = itemId;
    }

    /**
     * Constructs a new ItemNotFoundException with a custom message.
     *
     * @param itemId the ID of the item that was not found
     * @param message the detail message
     */
    public ItemNotFoundException(String itemId, String message) {
        super(message);
        this.itemId = itemId;
    }

    public String getItemId() {
        return itemId;
    }
}
