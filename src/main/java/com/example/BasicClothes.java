package com.example;

/**
 * Клас для представлення звичайного одягу.
 * Є конкретною реалізацією абстрактного класу Clothes.
 */
public class BasicClothes extends Clothes {

    public BasicClothes(String name, ClothingSize size, double price,
                        String brand, int quantity) {
        super(name, size, price, brand, quantity);
    }

    public BasicClothes(String name, ClothingSize size, ClothingType type,
                        double price, String brand, int quantity) {
        super(name, size, type, price, brand, quantity);
    }

    public BasicClothes(String name, String size, double price,
                        String brand, int quantity) {
        super(name, size, price, brand, quantity);
    }

    public BasicClothes(String name, String size, ClothingType type,
                        double price, String brand, int quantity) {
        super(name, size, type, price, brand, quantity);
    }

    public BasicClothes(Clothes other) {
        super(other);
    }
}

