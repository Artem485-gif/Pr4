package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести для перевірки UUID товарів.
 */
class UuidTest {

    /**
     * Перевіряє автоматичне створення UUID.
     */
    @Test
    void shouldGenerateUuidForClothes() {
        Clothes clothes = new BasicClothes(
                "Футболка", ClothingSize.M, 500,
                "Adidas", 2);

        assertNotNull(clothes.getUuid());
    }

    /**
     * Перевіряє унікальність UUID різних товарів.
     */
    @Test
    void shouldGenerateUniqueUuids() {
        Clothes first = new BasicClothes(
                "Футболка", ClothingSize.M, 500,
                "Adidas", 2);

        Clothes second = new BasicClothes(
                "Куртка", ClothingSize.L, 3000,
                "Nike", 1);

        assertNotEquals(first.getUuid(), second.getUuid());
    }

    /**
     * Перевіряє пошук товару за UUID.
     */
    @Test
    void shouldSearchByUuid() {
        Store store = new Store("Магазин одягу");

        Clothes clothes = new BasicClothes(
                "Футболка", ClothingSize.M, 500,
                "Adidas", 2);

        store.addNewClothes(clothes, 2);

        Clothes result = store.searchByUuid(
                clothes.getUuid().toString());

        assertNotNull(result);
        assertEquals(clothes.getUuid(), result.getUuid());
    }

    /**
     * Перевіряє пошук товару, якого немає в колекції.
     */
    @Test
    void shouldReturnNullWhenUuidNotFound() {
        Store store = new Store("Магазин одягу");

        assertNull(store.searchByUuid(
                "00000000-0000-0000-0000-000000000000"));
    }

    /**
     * Перевіряє обробку некоректного та порожнього UUID.
     */
    @Test
    void shouldThrowExceptionForInvalidUuid() {
        Store store = new Store("Магазин одягу");

        assertThrows(IllegalArgumentException.class,
                () -> store.searchByUuid("invalid-uuid"));

        assertThrows(IllegalArgumentException.class,
                () -> store.searchByUuid(""));
    }
}