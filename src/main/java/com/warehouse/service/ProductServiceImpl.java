package com.warehouse.service;

import com.warehouse.exception.DuplicateArticleException;
import com.warehouse.exception.InsufficientStockException;
import com.warehouse.exception.ProductNotFoundException;
import com.warehouse.model.Product;
import com.warehouse.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Реализация сервиса управления складом.
 * Содержит бизнес-логику для работы с товарами.
 * Использует Stream API для фильтрации и расчетов.
 */
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Product createProduct(String article, String name, String category, int quantity, BigDecimal price) {
        if (repository.existsByArticle(article)) {
            throw new DuplicateArticleException(article);
        }

        Product product = new Product(article, name, category, quantity, price);
        return repository.save(product);
    }

    @Override
    public void deleteProduct(String article) {
        if (!repository.existsByArticle(article)) {
            throw new ProductNotFoundException(article);
        }
        repository.deleteByArticle(article);
    }

    @Override
    public Product receiveProduct(String article, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество для приемки должно быть положительным");
        }

        Product product = findByArticle(article);
        product.setQuantity(product.getQuantity() + quantity);
        return repository.save(product);
    }

    @Override
    public Product shipProduct(String article, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество для отгрузки должно быть положительным");
        }

        Product product = findByArticle(article);
        int currentQuantity = product.getQuantity();

        if (currentQuantity < quantity) {
            throw new InsufficientStockException(article, quantity, currentQuantity);
        }

        product.setQuantity(currentQuantity - quantity);
        return repository.save(product);
    }

    @Override
    public Product findByArticle(String article) {
        return repository.findByArticle(article)
                .orElseThrow(() -> new ProductNotFoundException(article));
    }

    @Override
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    @Override
    public List<Product> getLowStockProducts(int threshold) {
        if (threshold < 0) {
            throw new IllegalArgumentException("Порог не может быть отрицательным");
        }

        return repository.findAll().stream()
                .filter(product -> product.getQuantity() < threshold)
                .toList();
    }

    @Override
    public BigDecimal calculateTotalInventoryValue() {
        return repository.findAll().stream()
                .map(Product::getTotalValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return repository.findAll().stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .toList();
    }
}
