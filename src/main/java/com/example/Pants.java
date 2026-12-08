package com.example;

/**
 * Дочірній клас для представлення штанів.
 * Успадковує основні характеристики від Clothes.
 */
public class Pants extends Clothes {

    private int waistSize;
    private int length;

    /**
     * Створює об'єкт штанів.
     *
     * @param name назва
     * @param size розмір
     * @param price ціна
     * @param brand бренд
     * @param quantity кількість
     * @param waistSize обхват талії у сантиметрах
     * @param length довжина штанів у сантиметрах
     */
    public Pants(String name, ClothingSize size, double price,
                 String brand, int quantity,
                 int waistSize, int length) {

        super(name, size, ClothingType.TROUSERS,
                price, brand, quantity);

        setWaistSize(waistSize);
        setLength(length);
    }

    public int getWaistSize() {
        return waistSize;
    }

    public void setWaistSize(int waistSize) {
        if (waistSize <= 0) {
            throw new IllegalArgumentException(
                    "Обхват талії повинен бути більшим за 0!");
        }
        this.waistSize = waistSize;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException(
                    "Довжина штанів повинна бути більшою за 0!");
        }
        this.length = length;
    }

    /**
     * Повертає інформацію про штани.
     *
     * @return текстове представлення об'єкта
     */
    @Override
    public String toString() {
        return "Pants{" +
                "name='" + getName() + '\'' +
                ", size=" + getSize() +
                ", price=" + getPrice() +
                ", brand='" + getBrand() + '\'' +
                ", quantity=" + getQuantity() +
                ", waistSize=" + waistSize + " см" +
                ", length=" + length + " см" +
                '}';
    }
}
