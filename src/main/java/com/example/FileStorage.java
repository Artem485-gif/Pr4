
package com.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;

/**
 * Клас для зчитування та збереження об'єктів одягу у файл.
 */
public class FileStorage {

    private static final String FILE_NAME = "input.txt";

    /**
     * Кодує текст у Base64.
     */
    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(
                value.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Декодує текст із Base64.
     */
    private static String decode(String value) {
        return new String(
                Base64.getDecoder().decode(value),
                StandardCharsets.UTF_8);
    }

    /**
     * Зберігає всі об'єкти колекції у файл.
     */
    public static void saveToFile(ArrayList<Clothes> clothesList) {
        try (BufferedWriter writer = Files.newBufferedWriter(
                Path.of(FILE_NAME), StandardCharsets.UTF_8)) {

            for (Clothes clothes : clothesList) {
                String line = "";

                if (clothes.getClass() == Pants.class) {
                    Pants pants = (Pants) clothes;

                    line = "P|" + encode(pants.getName())
                            + "|" + pants.getSize()
                            + "|" + pants.getPrice()
                            + "|" + encode(pants.getBrand())
                            + "|" + pants.getQuantity()
                            + "|" + pants.getWaistSize()
                            + "|" + pants.getLength();

                } else if (clothes.getClass() == Shirts.class) {
                    Shirts shirts = (Shirts) clothes;

                    line = "S|" + encode(shirts.getName())
                            + "|" + shirts.getSize()
                            + "|" + shirts.getPrice()
                            + "|" + encode(shirts.getBrand())
                            + "|" + shirts.getQuantity()
                            + "|" + encode(shirts.getSleeveType())
                            + "|" + shirts.getCollarSize();

                } else if (clothes.getClass() == Jacket.class) {
                    Jacket jacket = (Jacket) clothes;

                    line = "J|" + encode(jacket.getName())
                            + "|" + jacket.getSize()
                            + "|" + jacket.getPrice()
                            + "|" + encode(jacket.getBrand())
                            + "|" + jacket.getQuantity()
                            + "|" + encode(jacket.getSeason())
                            + "|" + jacket.isHasHood();

                } else if (clothes.getClass() == Shoes.class) {
                    Shoes shoes = (Shoes) clothes;

                    line = "SH|" + encode(shoes.getName())
                            + "|" + shoes.getSize()
                            + "|" + shoes.getPrice()
                            + "|" + encode(shoes.getBrand())
                            + "|" + shoes.getQuantity()
                            + "|" + shoes.getShoeSize()
                            + "|" + encode(shoes.getMaterial());

                } else if (clothes.getClass() == BasicClothes.class) {
                    line = "C|" + encode(clothes.getName())
                            + "|" + clothes.getSize()
                            + "|" + clothes.getType()
                            + "|" + clothes.getPrice()
                            + "|" + encode(clothes.getBrand())
                            + "|" + clothes.getQuantity();
                }

                if (!line.isEmpty()) {
                    writer.write(line);
                    writer.newLine();
                }
            }

            System.out.println("Дані успішно збережено у "
                    + FILE_NAME + ".");

        } catch (IOException e) {
            System.out.println("Помилка запису у файл: "
                    + e.getMessage());
        }
    }

    /**
     * Зчитує об'єкти з файлу та додає їх до колекції.
     */
    public static ArrayList<Clothes> loadFromFile() {
        ArrayList<Clothes> clothesList = new ArrayList<>();
        Path path = Path.of(FILE_NAME);

        if (!Files.exists(path)) {
            try {
                Files.createFile(path);
                System.out.println("Файл " + FILE_NAME
                        + " створено. Колекція порожня.");
            } catch (IOException e) {
                System.out.println("Не вдалося створити файл: "
                        + e.getMessage());
            }

            return clothesList;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    Clothes clothes = parseLine(line);
                    clothesList.add(clothes);

                } catch (IllegalArgumentException e) {
                    System.out.println("Помилка у рядку "
                            + lineNumber + ": " + e.getMessage());
                }
            }

            System.out.println("Завантажено об'єктів: "
                    + clothesList.size());

        } catch (IOException e) {
            System.out.println("Помилка читання файлу: "
                    + e.getMessage());
        }

        return clothesList;
    }

    /**
     * Перетворює один рядок файлу на відповідний об'єкт.
     */
    private static Clothes parseLine(String line) {
        String[] parts = line.split("\\|", -1);

        try {
            String objectType = parts[0];

            switch (objectType) {
                case "C":
                    if (parts.length != 7) {
                        throw new IllegalArgumentException(
                                "Неправильна кількість полів Clothes.");
                    }

                    return new BasicClothes(
                            decode(parts[1]),
                            ClothingSize.valueOf(parts[2]),
                            ClothingType.valueOf(parts[3]),
                            Double.parseDouble(parts[4]),
                            decode(parts[5]),
                            Integer.parseInt(parts[6]));

                case "P":
                    if (parts.length != 8) {
                        throw new IllegalArgumentException(
                                "Неправильна кількість полів Pants.");
                    }

                    return new Pants(
                            decode(parts[1]),
                            ClothingSize.valueOf(parts[2]),
                            Double.parseDouble(parts[3]),
                            decode(parts[4]),
                            Integer.parseInt(parts[5]),
                            Integer.parseInt(parts[6]),
                            Integer.parseInt(parts[7]));

                case "S":
                    if (parts.length != 8) {
                        throw new IllegalArgumentException(
                                "Неправильна кількість полів Shirts.");
                    }

                    return new Shirts(
                            decode(parts[1]),
                            ClothingSize.valueOf(parts[2]),
                            Double.parseDouble(parts[3]),
                            decode(parts[4]),
                            Integer.parseInt(parts[5]),
                            decode(parts[6]),
                            Integer.parseInt(parts[7]));

                case "J":
                    if (parts.length != 8) {
                        throw new IllegalArgumentException(
                                "Неправильна кількість полів Jacket.");
                    }

                    if (!parts[7].equals("true")
                            && !parts[7].equals("false")) {
                        throw new IllegalArgumentException(
                                "Некоректне значення капюшона.");
                    }

                    return new Jacket(
                            decode(parts[1]),
                            ClothingSize.valueOf(parts[2]),
                            Double.parseDouble(parts[3]),
                            decode(parts[4]),
                            Integer.parseInt(parts[5]),
                            decode(parts[6]),
                            Boolean.parseBoolean(parts[7]));

                case "SH":
                    if (parts.length != 8) {
                        throw new IllegalArgumentException(
                                "Неправильна кількість полів Shoes.");
                    }

                    return new Shoes(
                            decode(parts[1]),
                            ClothingSize.valueOf(parts[2]),
                            Double.parseDouble(parts[3]),
                            decode(parts[4]),
                            Integer.parseInt(parts[5]),
                            Integer.parseInt(parts[6]),
                            decode(parts[7]));

                default:
                    throw new IllegalArgumentException(
                            "Невідомий тип об'єкта: " + objectType);
            }

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Некоректне числове значення.");
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }
}
