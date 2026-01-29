# Inventory Management System (Система управления складским учетом)

Консольное приложение на Java для учета товаров на складе.

## Описание

Система позволяет:
- Управлять товарами (создание, удаление, обновление количества)
- Искать товары по артикулу
- Фильтровать товары по категориям и критическому остатку
- Рассчитывать общую стоимость товаров на складе

## Технологический стек

- **Язык**: Java 17+
- **Система сборки**: Maven
- **Тестирование**: JUnit 5

## Структура проекта

```
src/
├── main/java/com/warehouse/
│   ├── Main.java                    # Точка входа
│   ├── view/
│   │   └── ConsoleMenu.java         # Консольное меню (UI)
│   ├── model/
│   │   └── Product.java             # Модель товара (POJO)
│   ├── repository/
│   │   ├── ProductRepository.java   # Интерфейс репозитория
│   │   └── InMemoryProductRepository.java  # Реализация
│   ├── service/
│   │   ├── ProductService.java      # Интерфейс сервиса
│   │   └── ProductServiceImpl.java  # Бизнес-логика
│   └── exception/
│       ├── ProductNotFoundException.java
│       ├── InsufficientStockException.java
│       └── DuplicateArticleException.java
└── test/java/com/warehouse/
    ├── model/ProductTest.java
    ├── repository/InMemoryProductRepositoryTest.java
    └── service/ProductServiceTest.java
```

## Архитектура

Проект разделен на три слоя:
1. **Model** — POJO-классы (Product)
2. **Repository** — слой доступа к данным (хранение в коллекциях)
3. **Service** — бизнес-логика с валидацией

Применяются принципы SOLID и DRY. Используется Stream API для фильтрации и расчетов.

## Требования

- Java 17 или выше
- Maven 3.6+

## Сборка проекта

```bash
# Компиляция
mvn compile

# Сборка JAR
mvn package
```

## Запуск приложения

```bash
# Через Maven
mvn exec:java -Dexec.mainClass="com.warehouse.Main"

# Или через JAR после сборки
java -jar target/inventory-management-system-1.0-SNAPSHOT.jar
```

## Запуск тестов

```bash
# Запуск всех тестов
mvn test

# Запуск тестов с отчетом о покрытии
mvn test -Dmaven.test.failure.ignore=true
```

## Функциональность

### Управление товарами
- Создание товара с полями: артикул, название, категория, количество, цена
- Удаление товара по артикулу
- Приемка товара (увеличение количества)
- Отгрузка товара (уменьшение количества)

### Поиск и фильтрация
- Поиск товара по артикулу
- Список товаров с критическим остатком (ниже порога)
- Фильтрация по категории

### Расчеты
- Вычисление общей стоимости всех товаров на складе

### Валидация
- Запрет отрицательной цены и количества
- Проверка на дубликаты артикулов
- Custom Exceptions при нехватке товара

## Пользовательские исключения

| Исключение | Описание |
|------------|----------|
| `ProductNotFoundException` | Товар не найден по артикулу |
| `InsufficientStockException` | Недостаточно товара для отгрузки |
| `DuplicateArticleException` | Товар с таким артикулом уже существует |

## Автор

Студенческий проект

## Лицензия

MIT License
