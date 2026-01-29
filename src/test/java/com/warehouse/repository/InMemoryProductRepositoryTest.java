package com.warehouse.repository;

import com.warehouse.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для InMemoryProductRepository.
 */
class InMemoryProductRepositoryTest {

    private ProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    @DisplayName("Сохранение товара")
    void save_Success() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

        Product saved = repository.save(product);

        assertNotNull(saved);
        assertEquals(product.getArticle(), saved.getArticle());
    }

    @Test
    @DisplayName("Поиск товара по артикулу")
    void findByArticle_Found() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));
        repository.save(product);

        Optional<Product> found = repository.findByArticle("ART-001");

        assertTrue(found.isPresent());
        assertEquals("Ноутбук", found.get().getName());
    }

    @Test
    @DisplayName("Поиск несуществующего товара")
    void findByArticle_NotFound() {
        Optional<Product> found = repository.findByArticle("NON-EXISTENT");

        assertTrue(found.isEmpty());
    }

    @Test
    @DisplayName("Получение всех товаров")
    void findAll_Success() {
        repository.save(new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00")));
        repository.save(new Product("ART-002", "Мышь", "Электроника", 50, new BigDecimal("2000.00")));

        List<Product> products = repository.findAll();

        assertEquals(2, products.size());
    }

    @Test
    @DisplayName("Удаление товара")
    void deleteByArticle_Success() {
        repository.save(new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00")));

        boolean deleted = repository.deleteByArticle("ART-001");

        assertTrue(deleted);
        assertTrue(repository.findByArticle("ART-001").isEmpty());
    }

    @Test
    @DisplayName("Удаление несуществующего товара")
    void deleteByArticle_NotFound() {
        boolean deleted = repository.deleteByArticle("NON-EXISTENT");

        assertFalse(deleted);
    }

    @Test
    @DisplayName("Проверка существования товара")
    void existsByArticle_Exists() {
        repository.save(new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00")));

        assertTrue(repository.existsByArticle("ART-001"));
    }

    @Test
    @DisplayName("Проверка несуществующего товара")
    void existsByArticle_NotExists() {
        assertFalse(repository.existsByArticle("NON-EXISTENT"));
    }

    @Test
    @DisplayName("Подсчет количества товаров")
    void count_Success() {
        repository.save(new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00")));
        repository.save(new Product("ART-002", "Мышь", "Электроника", 50, new BigDecimal("2000.00")));

        assertEquals(2, repository.count());
    }

    @Test
    @DisplayName("Очистка репозитория")
    void clear_Success() {
        repository.save(new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00")));
        repository.save(new Product("ART-002", "Мышь", "Электроника", 50, new BigDecimal("2000.00")));

        repository.clear();

        assertEquals(0, repository.count());
        assertTrue(repository.findAll().isEmpty());
    }
}
