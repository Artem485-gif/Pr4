
package com.example;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Головний клас програми для керування одягом.
 * Демонструє наслідування та поліморфізм.
 */
public class Main {

    private final Scanner scanner = new Scanner(System.in);
    private final Store store = new Store("Магазин одягу");
    private DatabaseManager databaseManager;

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Вкажіть шлях до конфігураційного файлу!");
            return;
        }

        Main application = new Main();

        try (DatabaseManager database = new DatabaseManager(args[0])) {
            application.databaseManager = database;
            application.run();
        } catch (java.io.IOException | java.sql.SQLException
                 | IllegalArgumentException e) {
            System.out.println("Помилка роботи з базою даних: " + e.getMessage());
        }
    }

    /**
     * Головне меню програми.
     */
    private void run() {
        System.out.println("====================================");
        System.out.println("       ПРОГРАМА ОБЛІКУ ОДЯГУ");
        System.out.println("====================================");

        // Завантаження об'єктів із файлу під час запуску
        ArrayList<Clothes> loadedClothes = FileStorage.loadFromFile();
        for (Clothes clothes : loadedClothes) {
            store.addNewClothes(clothes, clothes.getQuantity());
        }

        boolean running = true;

        while (running) {
            System.out.println("\n========== ГОЛОВНЕ МЕНЮ ==========");
            System.out.println("1. Пошук об'єкта");
            System.out.println("2. Створити новий об'єкт");
            System.out.println("3. Вивести інформацію про всі об'єкти");
            System.out.println("4. Вивести відсортовану інформацію про всі об'єкти");
            System.out.println("5. Модифікувати товар");
            System.out.println("6. Видалити товар");
            System.out.println("7. Завершити роботу");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    searchMenu();
                    break;
                case "2":
                    createObjectMenu();
                    break;
                case "3":
                    showClothes();
                    break;
                case "4":
                    sortingMenu();
                    break;
                case "5":
                    modifyObjectMenu();
                    break;
                case "6":
                    deleteObjectMenu();
                    break;
                case "7":
                    FileStorage.saveToFile(store.getClothesList());
                    running = false;
                    System.out.println("Програму завершено.");
                    break;
                default:
                    System.out.println("Помилка! Введіть число від 1 до 7.");
            }
        }

        scanner.close();
    }

    /**
     * Підменю пошуку об'єктів.
     */
    /**
     * Підменю сортування товарів.
     */
    private void sortingMenu() {
        boolean sorting = true;

        while (sorting) {
            System.out.println("\n========== СОРТУВАННЯ ОДЯГУ ==========");
            System.out.println("1. Сортувати за назвою");
            System.out.println("2. Сортувати за ціною");
            System.out.println("3. Сортувати за брендом");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    store.displaySortedByName();
                    break;
                case "2":
                    store.displaySortedByPrice();
                    break;
                case "3":
                    store.displaySortedByBrand();
                    break;
                case "0":
                    sorting = false;
                    break;
                default:
                    System.out.println("Помилка! Введіть число від 0 до 3.");
            }
        }
    }
    private void searchMenu() {
        boolean searching = true;

        while (searching) {
            System.out.println("\n========== ПОШУК ОБ'ЄКТА ==========");
            System.out.println("1. Пошук за назвою");
            System.out.println("2. Пошук за брендом");
            System.out.println("3. Пошук за діапазоном цін");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Введіть назву одягу: ");
                    String name = scanner.nextLine().trim();
                    displaySearchResults(store.searchByName(name));
                    break;
                case "2":
                    System.out.print("Введіть бренд: ");
                    String brand = scanner.nextLine().trim();
                    displaySearchResults(store.searchByBrand(brand));
                    break;
                case "3":
                    double minPrice = readSearchPrice("Введіть мінімальну ціну: ");
                    double maxPrice = readSearchPrice("Введіть максимальну ціну: ");

                    while (maxPrice < minPrice) {
                        System.out.println("Максимальна ціна не може бути меншою за мінімальну.");
                        maxPrice = readSearchPrice("Введіть максимальну ціну ще раз: ");
                    }

                    displaySearchResults(store.searchByPriceRange(minPrice, maxPrice));
                    break;
                case "0":
                    searching = false;
                    break;
                default:
                    System.out.println("Помилка! Введіть число від 0 до 3.");
            }
        }
    }

    /**
     * Введення ціни для пошуку з перевіркою коректності.
     */
    private double readSearchPrice(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');

            try {
                double price = Double.parseDouble(input);

                if (price >= 0 && Double.isFinite(price)) {
                    return price;
                }

                System.out.println("Ціна повинна бути невід'ємним числом.");
            } catch (NumberFormatException exception) {
                System.out.println("Помилка! Введіть коректне число.");
            }
        }
    }

    /**
     * Виведення результатів пошуку.
     */
    private void displaySearchResults(ArrayList<Clothes> results) {
        if (results.isEmpty()) {
            System.out.println("За заданими критеріями об'єктів не знайдено.");
            return;
        }

        System.out.println("\n========== РЕЗУЛЬТАТИ ПОШУКУ ==========");
        for (Clothes clothes : results) {
            System.out.println(clothes);
            System.out.println("------------------------------------");
        }

        System.out.println("Знайдено об'єктів: " + results.size());
    }
    /**
     * Підменю вибору типу об'єкта.
     */
    private void createObjectMenu() {
        boolean choosing = true;

        while (choosing) {
            System.out.println("\n========== СТВОРЕННЯ ОБ'ЄКТА ==========");
            System.out.println("1. Clothes — звичайний одяг");
            System.out.println("2. Pants — штани");
            System.out.println("3. Shirts — сорочка");
            System.out.println("4. Jacket — куртка");
            System.out.println("5. Shoes — взуття");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createClothes();
                    break;
                case "2":
                    createPants();
                    break;
                case "3":
                    createShirts();
                    break;
                case "4":
                    createJacket();
                    break;
                case "5":
                    createShoes();
                    break;
                case "0":
                    choosing = false;
                    break;
                default:
                    System.out.println("Помилка! Введіть число від 0 до 5.");
            }
        }
    }

    /**
     * Створення звичайного об'єкта Clothes.
     */
    private void createClothes() {
        try {
            System.out.println("\n=== Створення Clothes ===");

            String name = readText("Назва одягу: ");
            ClothingSize size = readEnum(
                    "Розмір " + enumValues(ClothingSize.values()) + ": ",
                    ClothingSize.class);
            ClothingType type = readEnum(
                    "Тип " + enumValues(ClothingType.values()) + ": ",
                    ClothingType.class);

            double price = readDouble("Ціна: ");
            String brand = readText("Бренд: ");
            int quantity = readInt("Кількість: ");

            Clothes clothes = new BasicClothes(
                    name, size, type, price, brand, quantity);

            addObject(clothes);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створення об'єкта Pants.
     */
    private void createPants() {
        try {
            System.out.println("\n=== Створення Pants ===");

            String name = readText("Назва штанів: ");
            ClothingSize size = readEnum(
                    "Розмір " + enumValues(ClothingSize.values()) + ": ",
                    ClothingSize.class);

            double price = readDouble("Ціна: ");
            String brand = readText("Бренд: ");
            int quantity = readInt("Кількість: ");
            int waistSize = readInt("Обхват талії (см): ");
            int length = readInt("Довжина штанів (см): ");

            Pants pants = new Pants(
                    name, size, price, brand, quantity,
                    waistSize, length);

            addObject(pants);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створення об'єкта Shirts.
     */
    private void createShirts() {
        try {
            System.out.println("\n=== Створення Shirts ===");

            String name = readText("Назва сорочки: ");
            ClothingSize size = readEnum(
                    "Розмір " + enumValues(ClothingSize.values()) + ": ",
                    ClothingSize.class);

            double price = readDouble("Ціна: ");
            String brand = readText("Бренд: ");
            int quantity = readInt("Кількість: ");
            String sleeveType = readText("Тип рукава: ");
            int collarSize = readInt("Обхват коміра (см): ");

            Shirts shirts = new Shirts(
                    name, size, price, brand, quantity,
                    sleeveType, collarSize);

            addObject(shirts);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створення об'єкта Jacket.
     */
    private void createJacket() {
        try {
            System.out.println("\n=== Створення Jacket ===");

            String name = readText("Назва куртки: ");
            ClothingSize size = readEnum(
                    "Розмір " + enumValues(ClothingSize.values()) + ": ",
                    ClothingSize.class);

            double price = readDouble("Ціна: ");
            String brand = readText("Бренд: ");
            int quantity = readInt("Кількість: ");
            String season = readText("Сезон: ");
            boolean hasHood = readYesNo("Наявність капюшона (так/ні): ");

            Jacket jacket = new Jacket(
                    name, size, price, brand, quantity,
                    season, hasHood);

            addObject(jacket);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створення об'єкта Shoes.
     */
    private void createShoes() {
        try {
            System.out.println("\n=== Створення Shoes ===");

            String name = readText("Назва взуття: ");
            ClothingSize size = readEnum(
                    "Розмір " + enumValues(ClothingSize.values()) + ": ",
                    ClothingSize.class);

            double price = readDouble("Ціна: ");
            String brand = readText("Бренд: ");
            int quantity = readInt("Кількість: ");
            int shoeSize = readIntInRange(
                    "Розмір взуття (15-50): ", 15, 50);
            String material = readText("Матеріал: ");

            Shoes shoes = new Shoes(
                    name, size, price, brand, quantity,
                    shoeSize, material);

            addObject(shoes);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Додає створений об'єкт до спільного списку.
     */
    /**
     * Вибір товару для модифікації або видалення.
     */
    private Clothes selectClothesForChange() {
        ArrayList<Clothes> clothes = store.getClothesList();

        if (clothes.isEmpty()) {
            System.out.println("Список товарів порожній.");
            return null;
        }

        System.out.println("\n========== СПИСОК ТОВАРІВ ==========");

        for (int i = 0; i < clothes.size(); i++) {
            Clothes object = clothes.get(i);
            System.out.println((i + 1) + ". " + object);
            System.out.println("   UUID: " + object.getUuid());
        }

        int selected = readIntInRange(
                "Оберіть номер товару: ", 1, clothes.size());

        return clothes.get(selected - 1);
    }

    /**
     * Модифікація вибраного товару.
     */
    private void modifyObjectMenu() {
        System.out.println("\n========== МОДИФІКАЦІЯ ТОВАРУ ==========");

        Clothes existing = selectClothesForChange();

        if (existing == null) {
            return;
        }

        try {
            Clothes updated = createUpdatedObject(existing);

            if (store.update(existing, updated)) {
                System.out.println("Товар успішно модифіковано!");
                System.out.println("Оновлена інформація:");
                System.out.println(existing);
                if (!(existing instanceof BasicClothes)) {
                    System.out.println("UUID: " + existing.getUuid());
                }
            } else {
                System.out.println("Не вдалося модифікувати товар.");
            }

        } catch (ObjectNotFoundException e) {
            System.out.println("Помилка модифікації: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка модифікації: " + e.getMessage());
        }
    }

    /**
     * Створення оновленого об'єкта відповідного типу.
     */
    private Clothes createUpdatedObject(Clothes existing) {
        String name = readText("Нова назва: ");

        ClothingSize size = readEnum(
                "Новий розмір " + enumValues(ClothingSize.values()) + ": ",
                ClothingSize.class);

        double price = readDouble("Нова ціна: ");
        String brand = readText("Новий бренд: ");
        int quantity = readInt("Нова кількість: ");

        if (existing instanceof Pants) {
            Pants old = (Pants) existing;

            int waistSize = readInt("Новий обхват талії (см): ");
            int length = readInt("Нова довжина штанів (см): ");

            return new Pants(
                    name, size, price, brand, quantity,
                    waistSize, length);
        }

        if (existing instanceof Shirts) {
            String sleeveType = readText("Новий тип рукава: ");
            int collarSize = readInt("Новий обхват коміра (см): ");

            return new Shirts(
                    name, size, price, brand, quantity,
                    sleeveType, collarSize);
        }

        if (existing instanceof Jacket) {
            String season = readText("Новий сезон: ");
            boolean hasHood = readYesNo(
                    "Наявність капюшона (так/ні): ");

            return new Jacket(
                    name, size, price, brand, quantity,
                    season, hasHood);
        }

        if (existing instanceof Shoes) {
            int shoeSize = readIntInRange(
                    "Новий розмір взуття (15-50): ", 15, 50);
            String material = readText("Новий матеріал: ");

            return new Shoes(
                    name, size, price, brand, quantity,
                    shoeSize, material);
        }

        if (existing instanceof BasicClothes) {
            ClothingType type = readEnum(
                    "Новий тип " + enumValues(ClothingType.values()) + ": ",
                    ClothingType.class);

            return new BasicClothes(
                    name, size, type, price, brand, quantity);
        }

        throw new IllegalArgumentException(
                "Невідомий тип товару.");
    }

    /**
     * Видалення вибраного товару.
     */
    private void deleteObjectMenu() {
        System.out.println("\n========== ВИДАЛЕННЯ ТОВАРУ ==========");

        Clothes existing = selectClothesForChange();

        if (existing == null) {
            return;
        }

        System.out.println("\nВибраний товар:");
        System.out.println(existing);

        boolean confirmed = readYesNo(
                "Підтвердити видалення (так/ні): ");

        if (!confirmed) {
            System.out.println("Видалення скасовано.");
            return;
        }

        try {
            if (store.delete(existing)) {
                System.out.println("Товар успішно видалено!");
            }
        } catch (ObjectNotFoundException | InvalidFieldValueException e) {
            System.out.println("Помилка видалення: " + e.getMessage());
        }
    }
    private void addObject(Clothes object) {
        store.addNewClothes(object, object.getQuantity());

        try {
            databaseManager.saveClothes(object);
            System.out.println("\nОб'єкт успішно додано до списку та бази даних!");
        } catch (java.sql.SQLException e) {
            System.out.println("Помилка збереження в базу даних: " + e.getMessage());
        }

        System.out.println(object);
    }

    /**
     * Виведення інформації про всі об'єкти.
     * Використовується поліморфний виклик toString().
     */
    private void showClothes() {
        System.out.println("\n========== СПИСОК ОДЯГУ ==========");

        store.displayAllClothes();
    }

    /**
     * Зчитування непорожнього тексту.
     */
    private String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Помилка! Поле не може бути порожнім.");
        }
    }

    /**
     * Зчитування додатного числа.
     */
    private double readDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                double value = Double.parseDouble(
                        scanner.nextLine().trim().replace(',', '.'));

                if (Double.isFinite(value) && value > 0) {
                    return value;
                }

                System.out.println("Помилка! Число повинно бути більшим за 0.");

            } catch (NumberFormatException e) {
                System.out.println("Помилка! Введіть числове значення.");
            }
        }
    }

    /**
     * Зчитування додатного цілого числа.
     */
    private int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(scanner.nextLine().trim());

                if (value > 0) {
                    return value;
                }

                System.out.println("Помилка! Число повинно бути більшим за 0.");

            } catch (NumberFormatException e) {
                System.out.println("Помилка! Введіть ціле число.");
            }
        }
    }

    /**
     * Зчитування цілого числа в заданому діапазоні.
     */
    private int readIntInRange(String message, int min, int max) {
        while (true) {
            int value = readInt(message);

            if (value >= min && value <= max) {
                return value;
            }

            System.out.println("Помилка! Значення повинно бути від "
                    + min + " до " + max + ".");
        }
    }

    /**
     * Зчитування відповіді так/ні.
     */
    private boolean readYesNo(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim().toLowerCase();

            if (value.equals("так") || value.equals("т")) {
                return true;
            }

            if (value.equals("ні") || value.equals("н")) {
                return false;
            }

            System.out.println("Помилка! Введіть «так» або «ні».");
        }
    }

    /**
     * Зчитування значення перерахування.
     */
    private <T extends Enum<T>> T readEnum(
            String message, Class<T> enumClass) {

        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim().toUpperCase();

            try {
                return Enum.valueOf(enumClass, value);
            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Помилка! Введіть одне зі значень перерахування.");
            }
        }
    }

    /**
     * Формування рядка доступних значень перерахування.
     */
    private <T extends Enum<T>> String enumValues(T[] values) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                result.append(", ");
            }

            result.append(values[i].name());
        }

        return result.toString();
    }
}
