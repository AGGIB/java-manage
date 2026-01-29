package com.warehouse.exception;

/**
 * Исключение, выбрасываемое при попытке добавить товар с уже существующим артикулом.
 */
public class DuplicateArticleException extends RuntimeException {
    
    public DuplicateArticleException(String article) {
        super("Товар с артикулом '" + article + "' уже существует");
    }
}
