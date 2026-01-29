package com.warehouse.repository;

import com.warehouse.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Реализация репозитория товаров с хранением в памяти (в коллекциях).
 * Использует ConcurrentHashMap для потокобезопасности.
 */
public class InMemoryProductRepository implements ProductRepository {
    
    private final Map<String, Product> products = new ConcurrentHashMap<>();

    @Override
    public Product save(Product product) {
        products.put(product.getArticle(), product);
        return product;
    }

    @Override
    public Optional<Product> findByArticle(String article) {
        return Optional.ofNullable(products.get(article));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public boolean deleteByArticle(String article) {
        return products.remove(article) != null;
    }

    @Override
    public boolean existsByArticle(String article) {
        return products.containsKey(article);
    }

    @Override
    public int count() {
        return products.size();
    }

    @Override
    public void clear() {
        products.clear();
    }
}
