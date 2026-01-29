package com.warehouse.repository;

import com.warehouse.model.Product;

import java.util.List;
import java.util.Optional;

/**
 * Интерфейс репозитория для работы с товарами.
 * Определяет базовые операции CRUD для хранилища товаров.
 */
public interface ProductRepository {
    
    /**
     * Сохраняет товар в хранилище.
     *
     * @param product товар для сохранения
     * @return сохраненный товар
     */
    Product save(Product product);
    
    /**
     * Находит товар по артикулу.
     *
     * @param article артикул товара
     * @return Optional с товаром, если найден
     */
    Optional<Product> findByArticle(String article);
    
    /**
     * Возвращает все товары.
     *
     * @return список всех товаров
     */
    List<Product> findAll();
    
    /**
     * Удаляет товар по артикулу.
     *
     * @param article артикул товара
     * @return true, если товар был удален
     */
    boolean deleteByArticle(String article);
    
    /**
     * Проверяет существование товара по артикулу.
     *
     * @param article артикул товара
     * @return true, если товар существует
     */
    boolean existsByArticle(String article);
    
    /**
     * Возвращает количество товаров в хранилище.
     *
     * @return количество товаров
     */
    int count();
    
    /**
     * Очищает все хранилище.
     */
    void clear();
}
