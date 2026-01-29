package com.warehouse.service;

import com.warehouse.exception.DuplicateArticleException;
import com.warehouse.exception.InsufficientStockException;
import com.warehouse.exception.ProductNotFoundException;
import com.warehouse.model.Product;
import com.warehouse.repository.InMemoryProductRepository;
import com.warehouse.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для InventoryServiceImpl.
 * Покрывает все методы сервисного слоя с позитивными и негативными сценариями.
 */
class ProductServiceTest {

    private ProductService productService;
    private ProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
        productService = new ProductServiceImpl(repository);
    }

    @Nested
    @DisplayName("Тесты создания товара")
    class CreateProductTests {

        @Test
        @DisplayName("Успешное создание товара")
        void createProduct_Success() {
            Product product = productService.createProduct(
                    "ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

            assertNotNull(product);
            assertEquals("ART-001", product.getArticle());
            assertEquals("Ноутбук", product.getName());
            assertEquals("Электроника", product.getCategory());
            assertEquals(10, product.getQuantity());
            assertEquals(new BigDecimal("50000.00"), product.getPrice());
        }

        @Test
        @DisplayName("Создание товара с нулевым количеством")
        void createProduct_ZeroQuantity_Success() {
            Product product = productService.createProduct(
                    "ART-001", "Ноутбук", "Электроника", 0, new BigDecimal("50000.00"));

            assertNotNull(product);
            assertEquals(0, product.getQuantity());
        }

        @Test
        @DisplayName("Ошибка при создании товара с дублирующимся артикулом")
        void createProduct_DuplicateArticle_ThrowsException() {
            productService.createProduct("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

            DuplicateArticleException exception = assertThrows(
                    DuplicateArticleException.class,
                    () -> productService.createProduct("ART-001", "Другой товар", "Другая", 5,
                            new BigDecimal("1000.00")));

            assertTrue(exception.getMessage().contains("ART-001"));
        }

        @Test
        @DisplayName("Ошибка при создании товара с отрицательным количеством")
        void createProduct_NegativeQuantity_ThrowsException() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> productService.createProduct("ART-001", "Ноутбук", "Электроника", -5,
                            new BigDecimal("50000.00")));
        }

        @Test
        @DisplayName("Ошибка при создании товара с отрицательной ценой")
        void createProduct_NegativePrice_ThrowsException() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> productService.createProduct("ART-001", "Ноутбук", "Электроника", 10,
                            new BigDecimal("-100.00")));
        }

        @Test
        @DisplayName("Ошибка при создании товара с пустым артикулом")
        void createProduct_EmptyArticle_ThrowsException() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> productService.createProduct("", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00")));
        }
    }

    @Nested
    @DisplayName("Тесты удаления товара")
    class DeleteProductTests {

        @Test
        @DisplayName("Успешное удаление товара")
        void deleteProduct_Success() {
            productService.createProduct("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

            assertDoesNotThrow(() -> productService.deleteProduct("ART-001"));
            assertThrows(ProductNotFoundException.class, () -> productService.findByArticle("ART-001"));
        }

        @Test
        @DisplayName("Ошибка при удалении несуществующего товара")
        void deleteProduct_NotFound_ThrowsException() {
            ProductNotFoundException exception = assertThrows(
                    ProductNotFoundException.class,
                    () -> productService.deleteProduct("NON-EXISTENT"));

            assertTrue(exception.getMessage().contains("NON-EXISTENT"));
        }
    }

    @Nested
    @DisplayName("Тесты приемки товара")
    class ReceiveProductTests {

        @BeforeEach
        void setUpProduct() {
            productService.createProduct("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));
        }

        @Test
        @DisplayName("Успешная приемка товара")
        void receiveProduct_Success() {
            Product updated = productService.receiveProduct("ART-001", 5);

            assertEquals(15, updated.getQuantity());
        }

        @Test
        @DisplayName("Ошибка при приемке несуществующего товара")
        void receiveProduct_NotFound_ThrowsException() {
            assertThrows(
                    ProductNotFoundException.class,
                    () -> productService.receiveProduct("NON-EXISTENT", 5));
        }

        @Test
        @DisplayName("Ошибка при приемке с нулевым количеством")
        void receiveProduct_ZeroQuantity_ThrowsException() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> productService.receiveProduct("ART-001", 0));
        }

        @Test
        @DisplayName("Ошибка при приемке с отрицательным количеством")
        void receiveProduct_NegativeQuantity_ThrowsException() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> productService.receiveProduct("ART-001", -5));
        }
    }

    @Nested
    @DisplayName("Тесты отгрузки товара")
    class ShipProductTests {

        @BeforeEach
        void setUpProduct() {
            productService.createProduct("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));
        }

        @Test
        @DisplayName("Успешная отгрузка товара")
        void shipProduct_Success() {
            Product updated = productService.shipProduct("ART-001", 3);

            assertEquals(7, updated.getQuantity());
        }

        @Test
        @DisplayName("Успешная отгрузка всего товара")
        void shipProduct_AllQuantity_Success() {
            Product updated = productService.shipProduct("ART-001", 10);

            assertEquals(0, updated.getQuantity());
        }

        @Test
        @DisplayName("Ошибка при отгрузке больше, чем есть на складе")
        void shipProduct_InsufficientStock_ThrowsException() {
            InsufficientStockException exception = assertThrows(
                    InsufficientStockException.class,
                    () -> productService.shipProduct("ART-001", 15));

            assertEquals("ART-001", exception.getArticle());
            assertEquals(15, exception.getRequested());
            assertEquals(10, exception.getAvailable());
        }

        @Test
        @DisplayName("Ошибка при отгрузке несуществующего товара")
        void shipProduct_NotFound_ThrowsException() {
            assertThrows(
                    ProductNotFoundException.class,
                    () -> productService.shipProduct("NON-EXISTENT", 5));
        }

        @Test
        @DisplayName("Ошибка при отгрузке с нулевым количеством")
        void shipProduct_ZeroQuantity_ThrowsException() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> productService.shipProduct("ART-001", 0));
        }

        @Test
        @DisplayName("Ошибка при отгрузке с отрицательным количеством")
        void shipProduct_NegativeQuantity_ThrowsException() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> productService.shipProduct("ART-001", -5));
        }
    }

    @Nested
    @DisplayName("Тесты поиска товара")
    class FindProductTests {

        @Test
        @DisplayName("Успешный поиск товара по артикулу")
        void findByArticle_Success() {
            productService.createProduct("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));

            Product found = productService.findByArticle("ART-001");

            assertNotNull(found);
            assertEquals("ART-001", found.getArticle());
            assertEquals("Ноутбук", found.getName());
        }

        @Test
        @DisplayName("Ошибка при поиске несуществующего товара")
        void findByArticle_NotFound_ThrowsException() {
            ProductNotFoundException exception = assertThrows(
                    ProductNotFoundException.class,
                    () -> productService.findByArticle("NON-EXISTENT"));

            assertTrue(exception.getMessage().contains("NON-EXISTENT"));
        }
    }

    @Nested
    @DisplayName("Тесты получения списка товаров")
    class GetAllProductsTests {

        @Test
        @DisplayName("Получение всех товаров")
        void getAllProducts_Success() {
            productService.createProduct("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));
            productService.createProduct("ART-002", "Мышь", "Электроника", 50, new BigDecimal("2000.00"));

            List<Product> products = productService.getAllProducts();

            assertEquals(2, products.size());
        }

        @Test
        @DisplayName("Получение пустого списка товаров")
        void getAllProducts_EmptyList() {
            List<Product> products = productService.getAllProducts();

            assertNotNull(products);
            assertTrue(products.isEmpty());
        }
    }

    @Nested
    @DisplayName("Тесты товаров с критическим остатком")
    class LowStockTests {

        @BeforeEach
        void setUpProducts() {
            productService.createProduct("TST-001", "Test Widget A", "Category 1", 10, new BigDecimal("100.00"));
            productService.createProduct("TST-002", "Test Widget B", "Category 1", 3, new BigDecimal("50.00"));
            productService.createProduct("TST-003", "Test Widget C", "Category 2", 5, new BigDecimal("200.00"));
            productService.createProduct("TST-004", "Expensive Widget", "Category 1", 1, new BigDecimal("1000.00"));
        }

        @Test
        @DisplayName("Получение товаров с остатком ниже порога")
        void getLowStockProducts_Success() {
            List<Product> lowStock = productService.getLowStockProducts(5);

            assertEquals(2, lowStock.size());
            assertTrue(lowStock.stream().allMatch(p -> p.getQuantity() < 5));
        }

        @Test
        @DisplayName("Нет товаров ниже порога")
        void getLowStockProducts_NoneBelow() {
            List<Product> lowStock = productService.getLowStockProducts(1);

            assertTrue(lowStock.isEmpty());
        }

        @Test
        @DisplayName("Все товары ниже порога")
        void getLowStockProducts_AllBelow() {
            List<Product> lowStock = productService.getLowStockProducts(100);

            assertEquals(4, lowStock.size());
        }

        @Test
        @DisplayName("Ошибка при отрицательном пороге")
        void getLowStockProducts_NegativeThreshold_ThrowsException() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> productService.getLowStockProducts(-1));
        }
    }

    @Nested
    @DisplayName("Тесты расчета общей стоимости")
    class TotalValueTests {

        @Test
        @DisplayName("Расчет общей стоимости склада")
        void calculateTotalInventoryValue_Success() {
            productService.createProduct("ART-001", "Ноутбук", "Электроника", 2, new BigDecimal("50000.00"));
            productService.createProduct("ART-002", "Мышь", "Электроника", 10, new BigDecimal("2000.00"));

            BigDecimal total = productService.calculateTotalInventoryValue();

            // 2 * 50000 + 10 * 2000 = 100000 + 20000 = 120000
            assertEquals(new BigDecimal("120000.00"), total);
        }

        @Test
        @DisplayName("Общая стоимость пустого склада")
        void calculateTotalInventoryValue_EmptyWarehouse() {
            BigDecimal total = productService.calculateTotalInventoryValue();

            assertEquals(BigDecimal.ZERO, total);
        }

        @Test
        @DisplayName("Расчет с товарами с нулевым количеством")
        void calculateTotalInventoryValue_WithZeroQuantity() {
            productService.createProduct("ART-001", "Ноутбук", "Электроника", 0, new BigDecimal("50000.00"));
            productService.createProduct("ART-002", "Мышь", "Электроника", 10, new BigDecimal("2000.00"));

            BigDecimal total = productService.calculateTotalInventoryValue();

            // 0 * 50000 + 10 * 2000 = 0 + 20000 = 20000
            assertEquals(new BigDecimal("20000.00"), total);
        }
    }

    @Nested
    @DisplayName("Тесты фильтрации по категории")
    class CategoryFilterTests {

        @BeforeEach
        void setUpProducts() {
            productService.createProduct("ART-001", "Ноутбук", "Электроника", 10, new BigDecimal("50000.00"));
            productService.createProduct("ART-002", "Мышь", "Электроника", 50, new BigDecimal("2000.00"));
            productService.createProduct("ART-003", "Стол", "Мебель", 5, new BigDecimal("15000.00"));
        }

        @Test
        @DisplayName("Фильтрация по существующей категории")
        void getProductsByCategory_Success() {
            List<Product> electronics = productService.getProductsByCategory("Электроника");

            assertEquals(2, electronics.size());
            assertTrue(electronics.stream().allMatch(p -> p.getCategory().equals("Электроника")));
        }

        @Test
        @DisplayName("Фильтрация без учета регистра")
        void getProductsByCategory_CaseInsensitive() {
            List<Product> electronics = productService.getProductsByCategory("ЭЛЕКТРОНИКА");

            assertEquals(2, electronics.size());
        }

        @Test
        @DisplayName("Фильтрация по несуществующей категории")
        void getProductsByCategory_NotFound() {
            List<Product> food = productService.getProductsByCategory("Еда");

            assertTrue(food.isEmpty());
        }
    }
}
