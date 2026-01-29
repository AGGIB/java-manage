package com.warehouse.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для модели Product.
 */
class ProductTest {

    @Test
    @DisplayName("Успешное создание товара")
    void createProduct_Success() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

        assertEquals("ART-001", product.getArticle());
        assertEquals("Ноутбук", product.getName());
        assertEquals("Электроника", product.getCategory());
        assertEquals(10, product.getQuantity());
        assertEquals(new BigDecimal("50000.00"), product.getPrice());
    }

    @Test
    @DisplayName("Ошибка при пустом артикуле")
    void createProduct_EmptyArticle_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00")));
    }

    @Test
    @DisplayName("Ошибка при null артикуле")
    void createProduct_NullArticle_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(null, "Ноутбук", "Электроника", 10, new BigDecimal("50000.00")));
    }

    @Test
    @DisplayName("Ошибка при отрицательном количестве")
    void createProduct_NegativeQuantity_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("ART-001", "Ноутбук", "Электроника", -5, new BigDecimal("50000.00")));
    }

    @Test
    @DisplayName("Ошибка при отрицательной цене")
    void createProduct_NegativePrice_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("-100.00")));
    }

    @Test
    @DisplayName("Ошибка при null цене")
    void createProduct_NullPrice_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("ART-001", "Ноутбук", "Электроника", 10, null));
    }

    @Test
    @DisplayName("Расчет общей стоимости товара")
    void getTotalValue_Success() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 3, new BigDecimal("50000.00"));

        BigDecimal totalValue = product.getTotalValue();

        assertEquals(new BigDecimal("150000.00"), totalValue);
    }

    @Test
    @DisplayName("Общая стоимость при нулевом количестве")
    void getTotalValue_ZeroQuantity() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 0, new BigDecimal("50000.00"));

        BigDecimal totalValue = product.getTotalValue();

        assertEquals(new BigDecimal("0.00"), totalValue);
    }

    @Test
    @DisplayName("Успешное обновление количества")
    void setQuantity_Success() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

        product.setQuantity(20);

        assertEquals(20, product.getQuantity());
    }

    @Test
    @DisplayName("Ошибка при установке отрицательного количества")
    void setQuantity_Negative_ThrowsException() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

        assertThrows(IllegalArgumentException.class, () -> product.setQuantity(-5));
    }

    @Test
    @DisplayName("Успешное обновление цены")
    void setPrice_Success() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

        product.setPrice(new BigDecimal("60000.00"));

        assertEquals(new BigDecimal("60000.00"), product.getPrice());
    }

    @Test
    @DisplayName("Ошибка при установке отрицательной цены")
    void setPrice_Negative_ThrowsException() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

        assertThrows(IllegalArgumentException.class, () -> product.setPrice(new BigDecimal("-100.00")));
    }

    @Test
    @DisplayName("Сравнение товаров по артикулу (equals)")
    void equals_SameArticle() {
        Product product1 = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));
        Product product2 = new Product("ART-001", "Другое название", "Другая категория", 5, new BigDecimal("1000.00"));

        assertEquals(product1, product2);
    }

    @Test
    @DisplayName("Сравнение товаров с разными артикулами")
    void equals_DifferentArticle() {
        Product product1 = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));
        Product product2 = new Product("ART-002", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

        assertNotEquals(product1, product2);
    }

    @Test
    @DisplayName("hashCode одинаковый для одного артикула")
    void hashCode_SameArticle() {
        Product product1 = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));
        Product product2 = new Product("ART-001", "Другое", "Другое", 5, new BigDecimal("1000.00"));

        assertEquals(product1.hashCode(), product2.hashCode());
    }

    @Test
    @DisplayName("toString содержит всю информацию")
    void toString_ContainsAllFields() {
        Product product = new Product("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

        String str = product.toString();

        assertTrue(str.contains("ART-001"));
        assertTrue(str.contains("Ноутбук"));
        assertTrue(str.contains("Электроника"));
        assertTrue(str.contains("10"));
        assertTrue(str.contains("50000.00"));
    }
}
