package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HierarchyExtensionTest {

    @Test
    void testJacketCreation() {
        Jacket jacket = new Jacket(
                "Зимова куртка",
                ClothingSize.L,
                2500,
                "Puma",
                2,
                "Зима",
                true
        );

        assertEquals("Зимова куртка", jacket.getName());
        assertEquals("L", jacket.getSize());
        assertEquals(ClothingType.JACKET, jacket.getType());
        assertEquals(2500, jacket.getPrice());
        assertEquals("Puma", jacket.getBrand());
        assertEquals(2, jacket.getQuantity());
        assertEquals("Зима", jacket.getSeason());
        assertTrue(jacket.isHasHood());
    }

    @Test
    void testJacketSetters() {
        Jacket jacket = new Jacket(
                "Куртка",
                ClothingSize.M,
                1800,
                "Nike",
                1,
                "Осінь",
                false
        );

        jacket.setSeason("Весна");
        jacket.setHasHood(true);

        assertEquals("Весна", jacket.getSeason());
        assertTrue(jacket.isHasHood());
    }

    @Test
    void testJacketRejectsEmptySeason() {
        assertThrows(IllegalArgumentException.class, () ->
                new Jacket(
                        "Куртка",
                        ClothingSize.M,
                        1800,
                        "Nike",
                        1,
                        "",
                        false
                )
        );
    }

    @Test
    void testShoesCreation() {
        Shoes shoes = new Shoes(
                "Кросівки",
                ClothingSize.M,
                3000,
                "Nike",
                2,
                42,
                "Шкіра"
        );

        assertEquals("Кросівки", shoes.getName());
        assertEquals("M", shoes.getSize());
        assertEquals(ClothingType.SHOES, shoes.getType());
        assertEquals(3000, shoes.getPrice());
        assertEquals("Nike", shoes.getBrand());
        assertEquals(2, shoes.getQuantity());
        assertEquals(42, shoes.getShoeSize());
        assertEquals("Шкіра", shoes.getMaterial());
    }

    @Test
    void testShoesSetters() {
        Shoes shoes = new Shoes(
                "Черевики",
                ClothingSize.L,
                2200,
                "Adidas",
                3,
                40,
                "Замша"
        );

        shoes.setShoeSize(41);
        shoes.setMaterial("Шкіра");

        assertEquals(41, shoes.getShoeSize());
        assertEquals("Шкіра", shoes.getMaterial());
    }

    @Test
    void testShoesRejectInvalidValues() {
        Shoes shoes = new Shoes(
                "Кросівки",
                ClothingSize.M,
                3000,
                "Nike",
                2,
                42,
                "Шкіра"
        );

        assertThrows(IllegalArgumentException.class, () ->
                shoes.setShoeSize(10)
        );

        assertThrows(IllegalArgumentException.class, () ->
                shoes.setMaterial("")
        );
    }

    @Test
    void testPolymorphicToString() {
        Clothes jacket = new Jacket(
                "Куртка",
                ClothingSize.L,
                2500,
                "Puma",
                1,
                "Зима",
                true
        );

        Clothes shoes = new Shoes(
                "Кросівки",
                ClothingSize.M,
                3000,
                "Nike",
                2,
                42,
                "Шкіра"
        );

        assertTrue(jacket.toString().contains("Jacket"));
        assertTrue(jacket.toString().contains("Зима"));

        assertTrue(shoes.toString().contains("Shoes"));
        assertTrue(shoes.toString().contains("Шкіра"));
    }
}
