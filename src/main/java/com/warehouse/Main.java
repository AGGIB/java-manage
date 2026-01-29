package com.warehouse;

import com.warehouse.repository.InMemoryProductRepository;
import com.warehouse.repository.ProductRepository;
import com.warehouse.service.ProductService;
import com.warehouse.service.ProductServiceImpl;
import com.warehouse.view.ConsoleMenu;

/**
 * Главный класс приложения.
 * Отвечает за инициализацию компонентов и запуск UI.
 */
public class Main {

    public static void main(String[] args) {
        // Инициализация слоев
        ProductRepository repository = new InMemoryProductRepository();
        ProductService productService = new ProductServiceImpl(repository);

        // Запуск UI
        ConsoleMenu menu = new ConsoleMenu(productService);
        menu.start();
    }
}
