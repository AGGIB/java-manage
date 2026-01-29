package com.warehouse.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Модель товара на складе (POJO).
 * Содержит информацию о товаре: артикул, название, категорию, количество и цену.
 */
public class Product {
    
    private final String article;
    private String name;
    private String category;
    private int quantity;
    private BigDecimal price;

    /**
     * Создает новый товар.
     *
     * @param article  уникальный артикул товара
     * @param name     название товара
     * @param category категория товара
     * @param quantity количество на складе
     * @param price    цена товара
     * @throws IllegalArgumentException если артикул пустой, количество или цена отрицательные
     */
    public Product(String article, String name, String category, int quantity, BigDecimal price) {
        validateArticle(article);
        validateQuantity(quantity);
        validatePrice(price);
        
        this.article = article;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
    }

    private void validateArticle(String article) {
        if (article == null || article.isBlank()) {
            throw new IllegalArgumentException("Артикул не может быть пустым");
        }
    }

    private void validateQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным");
        }
    }

    private void validatePrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной или null");
        }
    }

    public String getArticle() {
        return article;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        validateQuantity(quantity);
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        validatePrice(price);
        this.price = price;
    }

    /**
     * Вычисляет общую стоимость товара (цена * количество).
     *
     * @return общая стоимость товара
     */
    public BigDecimal getTotalValue() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(article, product.article);
    }

    @Override
    public int hashCode() {
        return Objects.hash(article);
    }

    @Override
    public String toString() {
        return String.format("Product{article='%s', name='%s', category='%s', quantity=%d, price=%s}",
                article, name, category, quantity, price);
    }
}
