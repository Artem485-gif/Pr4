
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

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        Main application = new Main();
        application.run();
    }

    /**
     * Запускає головне меню програми.
     */
    private void run() {
        System.out.println("====================================");
        System.out.println("     ПРОГРАМА ОБЛІКУ ОДЯГУ");
        System.out.println("====================================");

        boolean running = true;

        while (running) {
            System.out.println("\n========== ГОЛОВНЕ МЕНЮ ==========");
            System.out.println("1. Створити звичайний об'єкт Clothes");
            System.out.println("2. Створити штани (Pants)");
            System.out.println("3. Створити сорочку (Shirts)");
            System.out.println("4. Вивести всі об'єкти");
            System.out.println("5. Завершити роботу");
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
                    showClothes();
                    break;
                case "5":
                    running = false;
                    System.out.println("Програму завершено.");
                    break;
                default:
                    System.out.println(
                            "Помилка! Введіть число від 1 до 5.");
            }
        }

        scanner.close();
    }

    /**
     * Створює звичайний об'єкт одягу.
     */
    private void createClothes() {
        try {
            System.out.println("\n=== Створення об'єкта Clothes ===");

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

            clothesList.add(clothes);

            System.out.println("Об'єкт Clothes успішно створено!");
            System.out.println(clothes);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює об'єкт дочірнього класу Pants.
     */
    private void createPants() {
        try {
            System.out.println("\n=== Створення штанів Pants ===");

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

            clothesList.add(pants);

            System.out.println("Об'єкт Pants успішно створено!");
            System.out.println(pants);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює об'єкт дочірнього класу Shirts.
     */
    private void createShirts() {
        try {
            System.out.println("\n=== Створення сорочки Shirts ===");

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

            clothesList.add(shirts);

            System.out.println("Об'єкт Shirts успішно створено!");
            System.out.println(shirts);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Виводить інформацію про всі створені об'єкти.
     * Поліморфізм забезпечує виклик відповідного toString().
     */
    private void showClothes() {
        System.out.println("\n=== Список одягу ===");

        if (clothesList.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }

        for (int i = 0; i < clothesList.size(); i++) {
            System.out.println((i + 1) + ". " + clothesList.get(i));
        }
    }

    /**
     * Зчитує непорожній текст із клавіатури.
     *
     * @param message повідомлення для користувача
     * @return введений текст
     */
    private String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println(
                    "Помилка! Поле не може бути порожнім.");
        }
    }

    /**
     * Зчитує та перевіряє додатне число.
     *
     * @param message повідомлення для користувача
     * @return введене число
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

                System.out.println(
                        "Помилка! Ціна повинна бути більшою за 0.");

            } catch (NumberFormatException e) {
                System.out.println(
                        "Помилка! Введіть числове значення.");
            }
        }
    }

    /**
     * Зчитує та перевіряє додатне ціле число.
     *
     * @param message повідомлення для користувача
     * @return введене ціле число
     */
    private int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(
                        scanner.nextLine().trim());

                if (value > 0) {
                    return value;
                }

                System.out.println(
                        "Помилка! Число повинно бути більшим за 0.");

            } catch (NumberFormatException e) {
                System.out.println(
                        "Помилка! Введіть ціле число.");
            }
        }
    }

    /**
     * Зчитує значення перерахування.
     *
     * @param message повідомлення для користувача
     * @param enumClass клас перерахування
     * @param <T> тип перерахування
     * @return вибране значення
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
     * Формує рядок із доступних значень перерахування.
     *
     * @param values масив значень перерахування
     * @param <T> тип перерахування
     * @return рядок із доступними значеннями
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
