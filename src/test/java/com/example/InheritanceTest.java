
package com.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class InheritanceTest {

    @Test
    void shouldCreatePantsObject() {
        Pants pants = new Pants(
                "Джинси",
                ClothingSize.L,
                1499,
                "Zara",
                3,
                67,
                110
        );

        assertEquals("Джинси", pants.getName());
        assertEquals("L", pants.getSize());
        assertEquals(1499, pants.getPrice());
        assertEquals("Zara", pants.getBrand());
        assertEquals(3, pants.getQuantity());
        assertEquals(67, pants.getWaistSize());
        assertEquals(110, pants.getLength());
    }

    @Test
    void shouldCreateShirtsObject() {
        Shirts shirts = new Shirts(
                "Сорочка",
                ClothingSize.M,
                999,
                "Adidas",
                7,
                "Довгий",
                40
        );

        assertEquals("Сорочка", shirts.getName());
        assertEquals("M", shirts.getSize());
        assertEquals(999, shirts.getPrice());
        assertEquals("Adidas", shirts.getBrand());
        assertEquals(7, shirts.getQuantity());
        assertEquals("Довгий", shirts.getSleeveType());
        assertEquals(40, shirts.getCollarSize());
    }

    @Test
    void shouldStoreDifferentObjectsInOneArrayList() {
        ArrayList<Clothes> clothesList = new ArrayList<>();

        Clothes clothes = new BasicClothes(
                "Футболка",
                ClothingSize.M,
                ClothingType.T_SHIRT,
                500,
                "Nike",
                5
        );

        Pants pants = new Pants(
                "Джинси",
                ClothingSize.L,
                1499,
                "Zara",
                3,
                67,
                110
        );

        Shirts shirts = new Shirts(
                "Сорочка",
                ClothingSize.M,
                999,
                "Adidas",
                7,
                "Довгий",
                40
        );

        clothesList.add(clothes);
        clothesList.add(pants);
        clothesList.add(shirts);

        assertEquals(3, clothesList.size());
        assertTrue(clothesList.get(0) instanceof Clothes);
        assertTrue(clothesList.get(1) instanceof Pants);
        assertTrue(clothesList.get(2) instanceof Shirts);
    }

    @Test
    void shouldUsePolymorphicToString() {
        ArrayList<Clothes> clothesList = new ArrayList<>();

        clothesList.add(new BasicClothes(
                "Футболка",
                ClothingSize.M,
                ClothingType.T_SHIRT,
                500,
                "Nike",
                5
        ));

        clothesList.add(new Pants(
                "Джинси",
                ClothingSize.L,
                1499,
                "Zara",
                3,
                67,
                110
        ));

        clothesList.add(new Shirts(
                "Сорочка",
                ClothingSize.M,
                999,
                "Adidas",
                7,
                "Довгий",
                40
        ));

        assertTrue(clothesList.get(0).toString().startsWith("Clothes{"));
        assertTrue(clothesList.get(1).toString().startsWith("Pants{"));
        assertTrue(clothesList.get(2).toString().startsWith("Shirts{"));
    }

    @Test
    void shouldRejectInvalidPantsMeasurements() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pants(
                        "Джинси",
                        ClothingSize.M,
                        1000,
                        "Zara",
                        2,
                        0,
                        100
                )
        );

        assertThrows(IllegalArgumentException.class, () ->
                new Pants(
                        "Джинси",
                        ClothingSize.M,
                        1000,
                        "Zara",
                        2,
                        70,
                        0
                )
        );
    }

    @Test
    void shouldRejectInvalidShirtsMeasurements() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shirts(
                        "Сорочка",
                        ClothingSize.M,
                        1000,
                        "Zara",
                        2,
                        "Довгий",
                        0
                )
        );

        assertThrows(IllegalArgumentException.class, () ->
                new Shirts(
                        "Сорочка",
                        ClothingSize.M,
                        1000,
                        "Zara",
                        2,
                        " ",
                        40
                )
        );
    }
}
