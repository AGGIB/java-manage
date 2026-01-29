package com.warehouse.exception;

/**
 * Исключение, выбрасываемое когда товар не найден по артикулу.
 */
public class ProductNotFoundException extends RuntimeException {
    
    public ProductNotFoundException(String article) {
        super("Товар с артикулом '" + article + "' не найден");
    }
}
