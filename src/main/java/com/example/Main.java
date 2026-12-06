
package com.example;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Головний клас програми для керування одягом.
 * Демонструє наслідування та поліморфізм.
 */
public class Main {

    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<Clothes> clothesList = new ArrayList<>();

    public static void main(String[] args) {
        Main application = new Main();
        application.run();
    }

    /**
     * Головне меню програми.
     */
    private void run() {
        System.out.println("====================================");
        System.out.println("       ПРОГРАМА ОБЛІКУ ОДЯГУ");
        System.out.println("====================================");

        // Завантаження об'єктів із файлу під час запуску
        clothesList.addAll(FileStorage.loadFromFile());

        boolean running = true;

        while (running) {
            System.out.println("\n========== ГОЛОВНЕ МЕНЮ ==========");
            System.out.println("1. Пошук об'єкта");
            System.out.println("2. Створити новий об'єкт");
            System.out.println("3. Вивести інформацію про всі об'єкти");
            System.out.println("4. Завершити роботу");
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
                    FileStorage.saveToFile(clothesList);
                    running = false;
                    System.out.println("Програму завершено.");
                    break;
                default:
                    System.out.println("Помилка! Введіть число від 1 до 4.");
            }
        }

        scanner.close();
    }

    /**
     * Підменю пошуку об'єктів.
     */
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
                    displaySearchResults(searchByName(name));
                    break;
                case "2":
                    System.out.print("Введіть бренд: ");
                    String brand = scanner.nextLine().trim();
                    displaySearchResults(searchByBrand(brand));
                    break;
                case "3":
                    double minPrice = readSearchPrice("Введіть мінімальну ціну: ");
                    double maxPrice = readSearchPrice("Введіть максимальну ціну: ");

                    while (maxPrice < minPrice) {
                        System.out.println("Максимальна ціна не може бути меншою за мінімальну.");
                        maxPrice = readSearchPrice("Введіть максимальну ціну ще раз: ");
                    }

                    displaySearchResults(searchByPriceRange(minPrice, maxPrice));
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
     * Пошук об'єктів за назвою.
     */
    private ArrayList<Clothes> searchByName(String name) {
        ArrayList<Clothes> results = new ArrayList<>();
        String searchName = name.toLowerCase(java.util.Locale.ROOT);

        for (Clothes clothes : clothesList) {
            if (clothes.getName().toLowerCase(java.util.Locale.ROOT).contains(searchName)) {
                results.add(clothes);
            }
        }

        return results;
    }

    /**
     * Пошук об'єктів за брендом.
     */
    private ArrayList<Clothes> searchByBrand(String brand) {
        ArrayList<Clothes> results = new ArrayList<>();
        String searchBrand = brand.toLowerCase(java.util.Locale.ROOT);

        for (Clothes clothes : clothesList) {
            if (clothes.getBrand().toLowerCase(java.util.Locale.ROOT).contains(searchBrand)) {
                results.add(clothes);
            }
        }

        return results;
    }

    /**
     * Пошук об'єктів за діапазоном цін.
     */
    private ArrayList<Clothes> searchByPriceRange(double minPrice, double maxPrice) {
        ArrayList<Clothes> results = new ArrayList<>();

        for (Clothes clothes : clothesList) {
            if (clothes.getPrice() >= minPrice && clothes.getPrice() <= maxPrice) {
                results.add(clothes);
            }
        }

        return results;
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

            Clothes clothes = new Clothes(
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
    private void addObject(Clothes object) {
        clothesList.add(object);

        System.out.println("\nОб'єкт успішно створено та додано до списку!");
        System.out.println(object);
    }

    /**
     * Виведення інформації про всі об'єкти.
     * Використовується поліморфний виклик toString().
     */
    private void showClothes() {
        System.out.println("\n========== СПИСОК ОДЯГУ ==========");

        if (clothesList.isEmpty()) {
            System.out.println("Список порожній. Спочатку створіть об'єкт.");
            return;
        }

        System.out.println("Загальна кількість об'єктів: "
                + clothesList.size());

        for (int i = 0; i < clothesList.size(); i++) {
            System.out.println("\n" + (i + 1) + ". "
                    + clothesList.get(i));
        }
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


