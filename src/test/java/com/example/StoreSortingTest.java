package com.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести для перевірки сортування товарів за назвою.
 */
class StoreSortingTest {

    /**
     * Перевіряє сортування порожнього списку.
     */
    @Test
    void shouldReturnEmptyListWhenStoreIsEmpty() {
        Store store = new Store("Магазин одягу");

        assertTrue(store.getSortedClothes().isEmpty());
    }

    /**
     * Перевіряє сортування списку з одним товаром.
     */
    @Test
    void shouldSortListWithOneProduct() {
        Store store = new Store("Магазин одягу");

        Clothes clothes = new BasicClothes(
                "Футболка", ClothingSize.M, 500,
                "Adidas", 2);

        store.addNewClothes(clothes, 2);

        List<Clothes> sorted = store.getSortedClothes();

        assertEquals(1, sorted.size());
        assertSame(clothes, sorted.get(0));
    }

    /**
     * Перевіряє алфавітне сортування декількох товарів.
     */
    @Test
    void shouldSortSeveralProductsAlphabetically() {
        Store store = new Store("Магазин одягу");

        store.addNewClothes(
                new BasicClothes("Gamma", ClothingSize.M,
                        500, "Adidas", 1), 1);

        store.addNewClothes(
                new BasicClothes("Alpha", ClothingSize.L,
                        700, "Nike", 1), 1);

        store.addNewClothes(
                new BasicClothes("Beta", ClothingSize.S,
                        600, "Puma", 1), 1);

        List<String> sortedNames = store.getSortedClothes()
                .stream()
                .map(Clothes::getName)
                .toList();

        assertEquals(List.of("Alpha", "Beta", "Gamma"), sortedNames);
    }

    /**
     * Перевіряє, що сортування не змінює початковий список.
     */
    @Test
    void shouldNotChangeOriginalListOrder() {
        Store store = new Store("Магазин одягу");

        store.addNewClothes(
                new BasicClothes("Gamma", ClothingSize.M,
                        500, "Adidas", 1), 1);

        store.addNewClothes(
                new BasicClothes("Alpha", ClothingSize.L,
                        700, "Nike", 1), 1);

        store.getSortedClothes();

        List<String> originalNames = store.getClothesList()
                .stream()
                .map(Clothes::getName)
                .toList();

        assertEquals(List.of("Gamma", "Alpha"), originalNames);
    }

    /**
     * Перевіряє порівняння товарів за назвою.
     */
    @Test
    void shouldCompareProductsByName() {
        Clothes first = new BasicClothes(
                "Alpha", ClothingSize.M, 500,
                "Adidas", 1);

        Clothes second = new BasicClothes(
                "Beta", ClothingSize.M, 500,
                "Nike", 1);

        assertTrue(first.compareTo(second) < 0);
        assertTrue(second.compareTo(first) > 0);
        assertEquals(0, first.compareTo(first));
    }
}