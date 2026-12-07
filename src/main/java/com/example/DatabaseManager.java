package com.example;

import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Properties;

/**
 * Клас для керування підключенням до бази даних PostgreSQL.
 */
public class DatabaseManager implements AutoCloseable {

    private final Connection connection;

    /**
     * Створює підключення до бази даних.
     *
     * @param configPath шлях до файлу налаштувань
     */
    public DatabaseManager(String configPath)
            throws IOException, SQLException {

        String config = Files.readString(
                Path.of(configPath), StandardCharsets.UTF_8);

        if (config.startsWith("\uFEFF")) {
            config = config.substring(1);
        }

        Properties properties = new Properties();
        properties.load(new StringReader(config));

        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.user");
        String password = properties.getProperty("db.password");

        if (url == null || user == null || password == null) {
            throw new IllegalArgumentException(
                    "Не всі параметри підключення вказані у db.properties!");
        }

        connection = DriverManager.getConnection(url, user, password);
    }

    /**
     * Повертає активне підключення.
     *
     * @return JDBC-з'єднання
     */
    public Connection getConnection() {
        return connection;
    }

    /**
     * Зберігає товар у базі даних.
     *
     * @param clothes товар для збереження
     * @throws SQLException якщо сталася помилка SQL
     */
    public void saveClothes(Clothes clothes) throws SQLException {

        String sql = """
                INSERT INTO clothes (
                    item_class, name, size, clothing_type, price, brand,
                    quantity, waist_size, length, sleeve_type, collar_size,
                    season, has_hood, shoe_size, material
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String itemClass = "CLOTHES";

            if (clothes instanceof Pants) {
                itemClass = "PANTS";
            } else if (clothes instanceof Shirts) {
                itemClass = "SHIRTS";
            } else if (clothes instanceof Jacket) {
                itemClass = "JACKET";
            } else if (clothes instanceof Shoes) {
                itemClass = "SHOES";
            }

            statement.setString(1, itemClass);
            statement.setString(2, clothes.getName());
            statement.setString(3, clothes.getSize());
            statement.setString(4, clothes.getType().name());
            statement.setDouble(5, clothes.getPrice());
            statement.setString(6, clothes.getBrand());
            statement.setInt(7, clothes.getQuantity());

            statement.setNull(8, Types.INTEGER);
            statement.setNull(9, Types.INTEGER);
            statement.setNull(10, Types.VARCHAR);
            statement.setNull(11, Types.INTEGER);
            statement.setNull(12, Types.VARCHAR);
            statement.setNull(13, Types.BOOLEAN);
            statement.setNull(14, Types.NUMERIC);
            statement.setNull(15, Types.VARCHAR);

            if (clothes instanceof Pants pants) {
                statement.setInt(8, pants.getWaistSize());
                statement.setInt(9, pants.getLength());

            } else if (clothes instanceof Shirts shirts) {
                statement.setString(10, shirts.getSleeveType());
                statement.setInt(11, shirts.getCollarSize());

            } else if (clothes instanceof Jacket jacket) {
                statement.setString(12, jacket.getSeason());
                statement.setBoolean(13, jacket.isHasHood());

            } else if (clothes instanceof Shoes shoes) {
                statement.setInt(14, shoes.getShoeSize());
                statement.setString(15, shoes.getMaterial());
            }

            statement.executeUpdate();
        }
    }

    /**
     * Закриває підключення до бази даних.
     */
    @Override
    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}
