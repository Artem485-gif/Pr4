package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести для перевірки класу Store.
 */
class StoreTest {

    /**
     * Перевіряє додавання нового товару.
     */
    @Test
    void shouldAddNewClothes() {
        Store store = new Store("Магазин одягу");
        Clothes clothes = new BasicClothes(
                "Футболка", ClothingSize.M, 500,
                "Adidas", 2);

        store.addNewClothes(clothes, 2);

        assertEquals(1, store.getProductCount());
        assertEquals(2, store.getClothesList().get(0).getQuantity());
    }

    /**
     * Перевіряє збільшення кількості однакового товару.
     */
    @Test
    void shouldIncreaseQuantityForExistingProduct() {
        Store store = new Store("Магазин одягу");

        Clothes first = new BasicClothes(
                "Футболка", ClothingSize.M, 500,
                "Adidas", 2);

        Clothes second = new BasicClothes(
                "Футболка", ClothingSize.M, 500,
                "Adidas", 3);

        store.addNewClothes(first, 2);
        store.addNewClothes(second, 3);

        assertEquals(1, store.getProductCount());
        assertEquals(5, store.getClothesList().get(0).getQuantity());
    }

    /**
     * Перевіряє, що товари з різними характеристиками
     * залишаються окремими.
     */
    @Test
    void shouldKeepDifferentProductsSeparate() {
        Store store = new Store("Магазин одягу");

        Pants first = new Pants(
                "Штани", ClothingSize.M, 1200,
                "Nike", 2, 80, 100);

        Pants second = new Pants(
                "Штани", ClothingSize.M, 1200,
                "Nike", 3, 85, 100);

        store.addNewClothes(first, 2);
        store.addNewClothes(second, 3);

        assertEquals(2, store.getProductCount());
    }

    /**
     * Перевіряє пошук товарів за назвою.
     */
    @Test
    void shouldSearchByName() {
        Store store = new Store("Магазин одягу");

        store.addNewClothes(
                new BasicClothes("Футболка", ClothingSize.M,
                        500, "Adidas", 2), 2);

        store.addNewClothes(
                new BasicClothes("Куртка", ClothingSize.L,
                        3000, "Nike", 1), 1);

        assertEquals(1, store.searchByName("фут").size());
    }

    /**
     * Перевіряє пошук товарів за брендом.
     */
    @Test
    void shouldSearchByBrand() {
        Store store = new Store("Магазин одягу");

        store.addNewClothes(
                new BasicClothes("Футболка", ClothingSize.M,
                        500, "Adidas", 2), 2);

        store.addNewClothes(
                new BasicClothes("Куртка", ClothingSize.L,
                        3000, "Nike", 1), 1);

        assertEquals(1, store.searchByBrand("adidas").size());
    }

    /**
     * Перевіряє пошук за діапазоном цін.
     */
    @Test
    void shouldSearchByPriceRange() {
        Store store = new Store("Магазин одягу");

        store.addNewClothes(
                new BasicClothes("Футболка", ClothingSize.M,
                        500, "Adidas", 2), 2);

        store.addNewClothes(
                new BasicClothes("Куртка", ClothingSize.L,
                        3000, "Nike", 1), 1);

        assertEquals(1, store.searchByPriceRange(400, 600).size());
    }

    /**
     * Перевіряє обробку null під час додавання товару.
     */
    @Test
    void shouldThrowExceptionWhenAddingNull() {
        Store store = new Store("Магазин одягу");

        assertThrows(IllegalArgumentException.class,
                () -> store.addNewClothes(null, 1));
    }

    /**
     * Перевіряє обробку некоректної кількості.
     */
    @Test
    void shouldThrowExceptionWhenAddingInvalidQuantity() {
        Store store = new Store("Магазин одягу");

        Clothes clothes = new BasicClothes(
                "Футболка", ClothingSize.M, 500,
                "Adidas", 1);

        assertThrows(IllegalArgumentException.class,
                () -> store.addNewClothes(clothes, 0));
    }

    /**
     * Перевіряє обробку некоректного діапазону цін.
     */
    @Test
    void shouldThrowExceptionForInvalidPriceRange() {
        Store store = new Store("Магазин одягу");

        assertThrows(IllegalArgumentException.class,
                () -> store.searchByPriceRange(1000, 500));
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionForInvalidPrice() {
        assertThrows(InvalidFieldValueException.class,
                () -> new BasicClothes(
                        "Футболка", ClothingSize.M, 0, "Adidas", 1));
    }

    @Test
    void shouldThrowObjectNotFoundExceptionWhenDeletingMissingClothes() {
        Store store = new Store("Магазин одягу");
        Clothes clothes = new BasicClothes(
                "Футболка", ClothingSize.M, 500, "Adidas", 1);

        assertThrows(ObjectNotFoundException.class,
                () -> store.delete(clothes));
    }

    @Test
    void shouldThrowObjectNotFoundExceptionWhenUpdatingMissingClothes() {
        Store store = new Store("Магазин одягу");
        Clothes existing = new BasicClothes(
                "Футболка", ClothingSize.M, 500, "Adidas", 1);
        Clothes updated = new BasicClothes(
                "Футболка", ClothingSize.L, 600, "Adidas", 2);

        assertThrows(ObjectNotFoundException.class,
                () -> store.update(existing, updated));
    }
}