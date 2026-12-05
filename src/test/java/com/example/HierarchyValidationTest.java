package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HierarchyValidationTest {

    @Test
    void testShoesAcceptMinimumAndMaximumSizes() {
        Shoes minimum = new Shoes(
                "Кросівки", ClothingSize.M, 2000,
                "Nike", 2, 15, "Текстиль"
        );

        Shoes maximum = new Shoes(
                "Черевики", ClothingSize.L, 3000,
                "Adidas", 1, 50, "Шкіра"
        );

        assertEquals(15, minimum.getShoeSize());
        assertEquals(50, maximum.getShoeSize());
    }

    @Test
    void testShoesRejectSizesOutsideRange() {
        Shoes shoes = new Shoes(
                "Кросівки", ClothingSize.M, 2000,
                "Nike", 2, 40, "Текстиль"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> shoes.setShoeSize(14)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> shoes.setShoeSize(51)
        );
    }

    @Test
    void testJacketSeasonIsTrimmed() {
        Jacket jacket = new Jacket(
                "Куртка", ClothingSize.L, 2500,
                "Puma", 2, "  Зима  ", true
        );

        assertEquals("Зима", jacket.getSeason());
    }

    @Test
    void testJacketRejectsBlankSeason() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Jacket(
                        "Куртка", ClothingSize.L, 2500,
                        "Puma", 2, "   ", true
                )
        );
    }

    @Test
    void testShoesMaterialIsTrimmed() {
        Shoes shoes = new Shoes(
                "Черевики", ClothingSize.L, 3000,
                "Adidas", 1, 42, "  Шкіра  "
        );

        assertEquals("Шкіра", shoes.getMaterial());
    }

    @Test
    void testShoesRejectBlankMaterial() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Shoes(
                        "Черевики", ClothingSize.L, 3000,
                        "Adidas", 1, 42, "   "
                )
        );
    }
}
