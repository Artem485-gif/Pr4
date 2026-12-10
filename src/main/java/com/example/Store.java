package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.UUID;

/**
 * Клас магазину для зберігання колекції одягу.
 * Реалізує агрегацію об'єктів класу Clothes.
 */
public class Store {

    private String name;
    private ArrayList<Clothes> clothesList;

    public Store(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Назва магазину не може бути порожньою!");
        }

        this.name = name.trim();
        this.clothesList = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getProductCount() {
        return clothesList.size();
    }

    public ArrayList<Clothes> getClothesList() {
        return new ArrayList<>(clothesList);
    }

    /**
     * Додає товар або збільшує кількість існуючого.
     */
    public void addNewClothes(Clothes cl, int quantity) {
        if (cl == null) {
            throw new IllegalArgumentException(
                    "Товар не може бути null!");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Кількість повинна бути більшою за 0!");
        }

        for (Clothes existing : clothesList) {
            if (isSameProduct(existing, cl)) {
                existing.setQuantity(
                        existing.getQuantity() + quantity);
                return;
            }
        }

        cl.setQuantity(quantity);
        clothesList.add(cl);
    }

    /**
     * Порівнює товари без урахування їх кількості.
     */
    private boolean isSameProduct(Clothes first, Clothes second) {
        if (first.getClass() != second.getClass()) {
            return false;
        }

        boolean sameBasicFields =
                first.getName().equalsIgnoreCase(second.getName())
                && first.getClothingSize() == second.getClothingSize()
                && first.getType() == second.getType()
                && Double.compare(first.getPrice(),
                        second.getPrice()) == 0
                && first.getBrand().equalsIgnoreCase(second.getBrand());

        if (!sameBasicFields) {
            return false;
        }

        if (first instanceof Pants) {
            Pants p1 = (Pants) first;
            Pants p2 = (Pants) second;

            return p1.getWaistSize() == p2.getWaistSize()
                    && p1.getLength() == p2.getLength();
        }

        if (first instanceof Shirts) {
            Shirts s1 = (Shirts) first;
            Shirts s2 = (Shirts) second;

            return s1.getSleeveType().equalsIgnoreCase(
                    s2.getSleeveType())
                    && s1.getCollarSize() == s2.getCollarSize();
        }

        if (first instanceof Jacket) {
            Jacket j1 = (Jacket) first;
            Jacket j2 = (Jacket) second;

            return j1.getSeason().equalsIgnoreCase(j2.getSeason())
                    && j1.isHasHood() == j2.isHasHood();
        }

        if (first instanceof Shoes) {
            Shoes sh1 = (Shoes) first;
            Shoes sh2 = (Shoes) second;

            return sh1.getShoeSize() == sh2.getShoeSize()
                    && sh1.getMaterial().equalsIgnoreCase(
                            sh2.getMaterial());
        }

        return true;
    }

    /**
     * Модифікує дані товару в колекції.
     *
     * @param existingObject товар, який потрібно змінити
     * @param newObject нові дані товару
     * @return true, якщо товар успішно змінено
     */
    public boolean update(Clothes existingObject, Clothes newObject) {
        if (existingObject == null || newObject == null) { throw new InvalidFieldValueException("Об'єкт товару не може бути null."); }

        if (existingObject.getClass() != newObject.getClass()) { throw new InvalidFieldValueException("Типи товарів для оновлення не збігаються."); }

        for (Clothes clothes : clothesList) {
            if (clothes.getUuid().equals(existingObject.getUuid())) {
                clothes.setName(newObject.getName());
                clothes.setSize(newObject.getClothingSize());
                clothes.setType(newObject.getType());
                clothes.setPrice(newObject.getPrice());
                clothes.setBrand(newObject.getBrand());
                clothes.setQuantity(newObject.getQuantity());

                if (clothes instanceof Pants) {
                    Pants current = (Pants) clothes;
                    Pants updated = (Pants) newObject;
                    current.setWaistSize(updated.getWaistSize());
                    current.setLength(updated.getLength());

                } else if (clothes instanceof Shirts) {
                    Shirts current = (Shirts) clothes;
                    Shirts updated = (Shirts) newObject;
                    current.setSleeveType(updated.getSleeveType());
                    current.setCollarSize(updated.getCollarSize());

                } else if (clothes instanceof Jacket) {
                    Jacket current = (Jacket) clothes;
                    Jacket updated = (Jacket) newObject;
                    current.setSeason(updated.getSeason());
                    current.setHasHood(updated.isHasHood());

                } else if (clothes instanceof Shoes) {
                    Shoes current = (Shoes) clothes;
                    Shoes updated = (Shoes) newObject;
                    current.setShoeSize(updated.getShoeSize());
                    current.setMaterial(updated.getMaterial());
                }

                return true;
            }
        }
        throw new ObjectNotFoundException("Товар для оновлення не знайдено.");
    }

    /**
     * Видаляє товар із колекції за UUID.
     *
     * @param existingObject товар, який потрібно видалити
     * @return true, якщо товар успішно видалено
     */
    public boolean delete(Clothes existingObject) {
        if (existingObject == null) { throw new InvalidFieldValueException("Об'єкт товару не може бути null."); }

        for (int i = 0; i < clothesList.size(); i++) {
            if (clothesList.get(i).getUuid()
                    .equals(existingObject.getUuid())) {
                clothesList.remove(i);
                return true;
            }
        }
        throw new ObjectNotFoundException("Товар для видалення не знайдено.");
    }
    /**
     * Пошук за назвою.
     */
    public ArrayList<Clothes> searchByName(String name) {
        ArrayList<Clothes> results = new ArrayList<>();

        if (name == null || name.trim().isEmpty()) {
            return results;
        }

        String searchName = name.toLowerCase(Locale.ROOT);

        for (Clothes clothes : clothesList) {
            if (clothes.getName().toLowerCase(Locale.ROOT)
                    .contains(searchName)) {
                results.add(clothes);
            }
        }

        return results;
    }

    /**
     * Пошук за брендом.
     */
    public ArrayList<Clothes> searchByBrand(String brand) {
        ArrayList<Clothes> results = new ArrayList<>();

        if (brand == null || brand.trim().isEmpty()) {
            return results;
        }

        String searchBrand = brand.toLowerCase(Locale.ROOT);

        for (Clothes clothes : clothesList) {
            if (clothes.getBrand().toLowerCase(Locale.ROOT)
                    .contains(searchBrand)) {
                results.add(clothes);
            }
        }

        return results;
    }

    /**
     * Пошук за діапазоном цін.
     */
    public ArrayList<Clothes> searchByPriceRange(
            double minPrice, double maxPrice) {

        ArrayList<Clothes> results = new ArrayList<>();

        if (!Double.isFinite(minPrice)
                || !Double.isFinite(maxPrice)
                || minPrice < 0
                || maxPrice < minPrice) {
            throw new IllegalArgumentException(
                    "Некоректний діапазон цін!");
        }

        for (Clothes clothes : clothesList) {
            if (clothes.getPrice() >= minPrice
                    && clothes.getPrice() <= maxPrice) {
                results.add(clothes);
            }
        }

        return results;
    }

    /**
     * Пошук товару за UUID.
     *
     * @param uuidString UUID у текстовому форматі
     * @return знайдений товар або null
     * @throws IllegalArgumentException якщо UUID некоректний
     */
    public Clothes searchByUuid(String uuidString) {
        if (uuidString == null || uuidString.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "UUID не може бути порожнім!");
        }

        String normalizedUuid = uuidString.trim();
        UUID uuid;

        try {
            uuid = UUID.fromString(normalizedUuid);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Некоректний формат UUID!");
        }

        if (!uuid.toString().equalsIgnoreCase(normalizedUuid)) {
            throw new IllegalArgumentException(
                    "Некоректний формат UUID!");
        }

        for (Clothes clothes : clothesList) {
            if (clothes.getUuid().equals(uuid)) {
                return clothes;
            }
        }

        return null;
    }
    /**
     * Виведення всіх товарів.
     */
    public void displayAllClothes() {
        if (clothesList.isEmpty()) {
            System.out.println("Магазин не містить товарів.");
            return;
        }

        System.out.println("\nМагазин: " + name);
        System.out.println("Кількість різних товарів: "
                + clothesList.size());

        for (int i = 0; i < clothesList.size(); i++) {
            System.out.println((i + 1) + ". "
                    + clothesList.get(i));
        }
    }

    /**
     * Повертає відсортований список товарів за назвою.
     *
     * @return новий відсортований список товарів
     */
    /**
     * Сортування товарів за назвою.
     */
    public void displaySortedByName() {
        ArrayList<Clothes> sortedList =
                new ArrayList<>(clothesList);

        Comparator<Clothes> comparator =
                (o1, o2) -> o1.getName().compareToIgnoreCase(o2.getName());

        Collections.sort(sortedList, comparator);
        displaySortedList(sortedList);
    }

    /**
     * Сортування товарів за ціною.
     */
    public void displaySortedByPrice() {
        ArrayList<Clothes> sortedList =
                new ArrayList<>(clothesList);

        Comparator<Clothes> comparator =
                (o1, o2) -> Double.compare(o1.getPrice(), o2.getPrice());

        Collections.sort(sortedList, comparator);
        displaySortedList(sortedList);
    }

    /**
     * Сортування товарів за брендом.
     */
    public void displaySortedByBrand() {
        ArrayList<Clothes> sortedList =
                new ArrayList<>(clothesList);

        Comparator<Clothes> comparator =
                (o1, o2) -> o1.getBrand().compareToIgnoreCase(o2.getBrand());

        Collections.sort(sortedList, comparator);
        displaySortedList(sortedList);
    }

    /**
     * Виведення відсортованого списку товарів.
     */
    private void displaySortedList(ArrayList<Clothes> sortedList) {
        if (sortedList.isEmpty()) {
            System.out.println("Магазин не містить товарів.");
            return;
        }

        System.out.println("\n========== ВІДСОРТОВАНИЙ СПИСОК ОДЯГУ ==========");
        System.out.println("Кількість різних товарів: "
                + sortedList.size());

        for (int i = 0; i < sortedList.size(); i++) {
            System.out.println((i + 1) + ". " + sortedList.get(i));
        }
    }
    /**
     * Отримання копії списку, відсортованої за природним порядком.
     */
    public ArrayList<Clothes> getSortedClothes() {
        ArrayList<Clothes> sortedList = new ArrayList<>(clothesList);
        Collections.sort(sortedList);
        return sortedList;
    }
}
