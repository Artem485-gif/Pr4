package com.example;

/**
 * Дочірній клас для представлення курток.
 * Успадковує основні характеристики від Clothes.
 */
public class Jacket extends Clothes {

    private String season;
    private boolean hasHood;

    /**
     * Створює об'єкт куртки.
     *
     * @param name назва
     * @param size розмір
     * @param price ціна
     * @param brand бренд
     * @param quantity кількість
     * @param season сезон використання
     * @param hasHood наявність капюшона
     */
    public Jacket(String name, ClothingSize size, double price,
                  String brand, int quantity,
                  String season, boolean hasHood) {

        super(name, size, ClothingType.JACKET,
                price, brand, quantity);

        setSeason(season);
        this.hasHood = hasHood;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        if (season == null || season.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Сезон не може бути порожнім!");
        }
        this.season = season.trim();
    }

    public boolean isHasHood() {
        return hasHood;
    }

    public void setHasHood(boolean hasHood) {
        this.hasHood = hasHood;
    }

    /**
     * Повертає інформацію про куртку.
     *
     * @return текстове представлення об'єкта
     */
    @Override
    public String toString() {
        return "Jacket{" +
                "name='" + getName() + '\'' +
                ", size=" + getSize() +
                ", price=" + getPrice() +
                ", brand='" + getBrand() + '\'' +
                ", quantity=" + getQuantity() +
                ", season='" + season + '\'' +
                ", hasHood=" + (hasHood ? "так" : "ні") +
                '}';
    }
}
