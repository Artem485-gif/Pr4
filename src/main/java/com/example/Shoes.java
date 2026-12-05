package com.example;

/**
 * Дочірній клас для представлення взуття.
 * Успадковує основні характеристики від Clothes.
 */
public class Shoes extends Clothes {

    private int shoeSize;
    private String material;

    /**
     * Створює об'єкт взуття.
     *
     * @param name назва
     * @param size розмір одягу
     * @param price ціна
     * @param brand бренд
     * @param quantity кількість
     * @param shoeSize розмір взуття
     * @param material матеріал виготовлення
     */
    public Shoes(String name, ClothingSize size, double price,
                 String brand, int quantity,
                 int shoeSize, String material) {

        super(name, size, ClothingType.SHOES,
                price, brand, quantity);

        setShoeSize(shoeSize);
        setMaterial(material);
    }

    public int getShoeSize() {
        return shoeSize;
    }

    public void setShoeSize(int shoeSize) {
        if (shoeSize < 15 || shoeSize > 50) {
            throw new IllegalArgumentException(
                    "Розмір взуття повинен бути від 15 до 50!");
        }
        this.shoeSize = shoeSize;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if (material == null || material.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Матеріал не може бути порожнім!");
        }
        this.material = material.trim();
    }

    /**
     * Повертає інформацію про взуття.
     *
     * @return текстове представлення об'єкта
     */
    @Override
    public String toString() {
        return "Shoes{" +
                "name='" + getName() + '\'' +
                ", size=" + getSize() +
                ", price=" + getPrice() +
                ", brand='" + getBrand() + '\'' +
                ", quantity=" + getQuantity() +
                ", shoeSize=" + shoeSize +
                ", material='" + material + '\'' +
                '}';
    }
}
