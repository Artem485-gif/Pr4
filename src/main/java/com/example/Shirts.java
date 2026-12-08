package com.example;

/**
 * Дочірній клас для представлення сорочок.
 * Успадковує основні характеристики від Clothes.
 */
public class Shirts extends Clothes {

    private String sleeveType;
    private int collarSize;

    /**
     * Створює об'єкт сорочки.
     *
     * @param name назва
     * @param size розмір
     * @param price ціна
     * @param brand бренд
     * @param quantity кількість
     * @param sleeveType тип рукава
     * @param collarSize обхват коміра у сантиметрах
     */
    public Shirts(String name, ClothingSize size, double price,
                  String brand, int quantity,
                  String sleeveType, int collarSize) {

        super(name, size, ClothingType.SHIRT,
                price, brand, quantity);

        setSleeveType(sleeveType);
        setCollarSize(collarSize);
    }

    public String getSleeveType() {
        return sleeveType;
    }

    public void setSleeveType(String sleeveType) {
        if (sleeveType == null || sleeveType.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Тип рукава не може бути порожнім!");
        }
        this.sleeveType = sleeveType.trim();
    }

    public int getCollarSize() {
        return collarSize;
    }

    public void setCollarSize(int collarSize) {
        if (collarSize <= 0) {
            throw new IllegalArgumentException(
                    "Обхват коміра повинен бути більшим за 0!");
        }
        this.collarSize = collarSize;
    }

    /**
     * Повертає інформацію про сорочку.
     *
     * @return текстове представлення об'єкта
     */
    @Override
    public String toString() {
        return "Shirts{" +
                "name='" + getName() + '\'' +
                ", size=" + getSize() +
                ", price=" + getPrice() +
                ", brand='" + getBrand() + '\'' +
                ", quantity=" + getQuantity() +
                ", sleeveType='" + sleeveType + '\'' +
                ", collarSize=" + collarSize + " см" +
                '}';
    }
}
