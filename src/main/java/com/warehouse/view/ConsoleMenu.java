package com.warehouse.view;

import com.warehouse.model.Product;
import com.warehouse.service.ProductService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

/**
 * Класс для управления пользовательским интерфейсом консоли.
 */
public class ConsoleMenu {

    private final ProductService productService;
    private final Scanner scanner;

    public ConsoleMenu(ProductService productService) {
        this.productService = productService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Система управления складом ===");
        System.out.println();

        // Добавим демо-данные
        initDemoData();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            try {
                running = processChoice(choice);
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
            System.out.println();
        }

        System.out.println("До свидания!");
        scanner.close();
    }

    private void initDemoData() {
        try {
            productService.createProduct("CMT-500", "Цемент М500 50кг", "Сухие смеси", 100, new BigDecimal("450.00"));
            productService.createProduct("DRL-MK", "Дрель ударная Makita", "Инструменты", 12,
                    new BigDecimal("8500.00"));
            productService.createProduct("PNT-WHT", "Краска интерьерная 10л", "Отделка", 24, new BigDecimal("4200.00"));
            productService.createProduct("GLU-PL", "Клей для плитки 25кг", "Сухие смеси", 50, new BigDecimal("320.00"));
            productService.createProduct("GRN-DS", "Диск алмазный 125мм", "Расходники", 30, new BigDecimal("500.00"));
            System.out.println("Загружены демонстрационные данные (Строительный магазин)");
        } catch (Exception e) {
            System.out.println("Демо-данные уже существуют или ошибка инициализации: " + e.getMessage());
        }
    }

    private void printMenu() {
        System.out.println("--- Меню ---");
        System.out.println("1. Показать все товары");
        System.out.println("2. Добавить товар");
        System.out.println("3. Удалить товар");
        System.out.println("4. Найти товар по артикулу");
        System.out.println("5. Приемка товара");
        System.out.println("6. Отгрузка товара");
        System.out.println("7. Товары с критическим остатком");
        System.out.println("8. Общая стоимость склада");
        System.out.println("9. Товары по категории");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    private boolean processChoice(String choice) {
        switch (choice) {
            case "1" -> showAllProducts();
            case "2" -> addProduct();
            case "3" -> deleteProduct();
            case "4" -> findProduct();
            case "5" -> receiveProduct();
            case "6" -> shipProduct();
            case "7" -> showLowStock();
            case "8" -> showTotalValue();
            case "9" -> showByCategory();
            case "0" -> {
                return false;
            }
            default -> System.out.println("Неверный выбор. Попробуйте снова.");
        }
        return true;
    }

    private void showAllProducts() {
        List<Product> products = productService.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("Склад пуст.");
            return;
        }
        System.out.println("\n=== Все товары на складе ===");
        printProductsTable(products);
    }

    private void addProduct() {
        System.out.print("Артикул: ");
        String article = scanner.nextLine().trim();
        System.out.print("Название: ");
        String name = scanner.nextLine().trim();
        System.out.print("Категория: ");
        String category = scanner.nextLine().trim();
        System.out.print("Количество: ");
        int quantity = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Цена: ");
        BigDecimal price = new BigDecimal(scanner.nextLine().trim());

        Product product = productService.createProduct(article, name, category, quantity, price);
        System.out.println("Товар добавлен: " + product);
    }

    private void deleteProduct() {
        System.out.print("Артикул товара для удаления: ");
        String article = scanner.nextLine().trim();
        productService.deleteProduct(article);
        System.out.println("Товар удален.");
    }

    private void findProduct() {
        System.out.print("Артикул товара: ");
        String article = scanner.nextLine().trim();
        Product product = productService.findByArticle(article);
        System.out.println("Найден: " + product);
    }

    private void receiveProduct() {
        System.out.print("Артикул товара: ");
        String article = scanner.nextLine().trim();
        System.out.print("Количество для приемки: ");
        int quantity = Integer.parseInt(scanner.nextLine().trim());

        Product product = productService.receiveProduct(article, quantity);
        System.out.println("Приемка выполнена. Новое количество: " + product.getQuantity());
    }

    private void shipProduct() {
        System.out.print("Артикул товара: ");
        String article = scanner.nextLine().trim();
        System.out.print("Количество для отгрузки: ");
        int quantity = Integer.parseInt(scanner.nextLine().trim());

        Product product = productService.shipProduct(article, quantity);
        System.out.println("Отгрузка выполнена. Остаток: " + product.getQuantity());
    }

    private void showLowStock() {
        System.out.print("Пороговое значение: ");
        int threshold = Integer.parseInt(scanner.nextLine().trim());

        List<Product> products = productService.getLowStockProducts(threshold);
        if (products.isEmpty()) {
            System.out.println("Нет товаров с критическим остатком.");
            return;
        }
        System.out.println("\n=== Товары с остатком меньше " + threshold + " ===");
        printProductsTable(products);
    }

    private void showTotalValue() {
        BigDecimal total = productService.calculateTotalInventoryValue();
        System.out.printf("Общая стоимость склада: %.2f руб.%n", total);
    }

    private void showByCategory() {
        System.out.print("Категория: ");
        String category = scanner.nextLine().trim();

        List<Product> products = productService.getProductsByCategory(category);
        if (products.isEmpty()) {
            System.out.println("Товаров в категории '" + category + "' не найдено.");
            return;
        }
        System.out.println("\n=== Товары категории '" + category + "' ===");
        printProductsTable(products);
    }

    private void printProductsTable(List<Product> products) {
        System.out.println("-".repeat(90));
        System.out.printf("%-12s | %-25s | %-15s | %8s | %12s%n",
                "Артикул", "Название", "Категория", "Кол-во", "Цена");
        System.out.println("-".repeat(90));

        for (Product p : products) {
            System.out.printf("%-12s | %-25s | %-15s | %8d | %12.2f%n",
                    p.getArticle(),
                    truncate(p.getName(), 25),
                    truncate(p.getCategory(), 15),
                    p.getQuantity(),
                    p.getPrice());
        }
        System.out.println("-".repeat(90));
    }

    private String truncate(String str, int maxLength) {
        if (str == null)
            return "";
        return str.length() <= maxLength ? str : str.substring(0, maxLength - 3) + "...";
    }
}
