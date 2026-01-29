package com.warehouse.exception;

/**
 * Исключение, выбрасываемое при нехватке товара на складе.
 */
public class InsufficientStockException extends RuntimeException {
    
    private final String article;
    private final int requested;
    private final int available;

    public InsufficientStockException(String article, int requested, int available) {
        super(String.format("Недостаточно товара '%s' на складе. Запрошено: %d, доступно: %d",
                article, requested, available));
        this.article = article;
        this.requested = requested;
        this.available = available;
    }

    public String getArticle() {
        return article;
    }

    public int getRequested() {
        return requested;
    }

    public int getAvailable() {
        return available;
    }
}
