package com.warehouse.service;

import com.warehouse.model.Product;

import java.math.BigDecimal;
import java.util.List;

/**
 * Интерфейс сервиса управления складом.
 * Определяет бизнес-логику для работы с товарами.
 */
public interface ProductService {

    /**
     * Создает новый товар на складе.
     *
     * @param article  уникальный артикул
     * @param name     название товара
     * @param category категория товара
     * @param quantity начальное количество
     * @param price    цена товара
     * @return созданный товар
     */
    Product createProduct(String article, String name, String category, int quantity, BigDecimal price);

    /**
     * Удаляет товар по артикулу.
     *
     * @param article артикул товара
     */
    void deleteProduct(String article);

    /**
     * Выполняет приемку товара (увеличивает количество).
     *
     * @param article  артикул товара
     * @param quantity количество для приемки
     * @return обновленный товар
     */
    Product receiveProduct(String article, int quantity);

    /**
     * Выполняет отгрузку товара (уменьшает количество).
     *
     * @param article  артикул товара
     * @param quantity количество для отгрузки
     * @return обновленный товар
     */
    Product shipProduct(String article, int quantity);

    /**
     * Находит товар по артикулу.
     *
     * @param article артикул товара
     * @return найденный товар
     */
    Product findByArticle(String article);

    /**
     * Возвращает все товары.
     *
     * @return список всех товаров
     */
    List<Product> getAllProducts();

    /**
     * Возвращает товары с количеством ниже заданного порога (критический остаток).
     *
     * @param threshold пороговое значение
     * @return список товаров с критическим остатком
     */
    List<Product> getLowStockProducts(int threshold);

    /**
     * Вычисляет общую стоимость всех товаров на складе.
     *
     * @return общая стоимость
     */
    BigDecimal calculateTotalInventoryValue();

    /**
     * Возвращает товары определенной категории.
     *
     * @param category категория
     * @return список товаров категории
     */
    List<Product> getProductsByCategory(String category);
}
