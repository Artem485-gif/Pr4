package com.example;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {

    private final Store store = new Store("Магазин одягу");

    private final TextField nameField = new TextField();
    private final TextField brandField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField quantityField = new TextField();

    private final ComboBox<ClothingSize> sizeBox =
            new ComboBox<>();

    private final ComboBox<ClothingType> typeBox =
            new ComboBox<>();

    private final ListView<String> clothesList =
            new ListView<>();

    private final TextField uuidField = new TextField();
    private final TextArea detailsArea = new TextArea();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Магазин одягу — JavaFX");

        sizeBox.setItems(
                FXCollections.observableArrayList(ClothingSize.values()));
        sizeBox.setValue(ClothingSize.M);

        typeBox.setItems(
                FXCollections.observableArrayList(ClothingType.values()));
        typeBox.setValue(ClothingType.T_SHIRT);

        nameField.setPromptText("Назва товару");
        brandField.setPromptText("Бренд");
        priceField.setPromptText("Наприклад, 1500");
        quantityField.setPromptText("Кількість");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(15));

        form.add(new Label("Назва:"), 0, 0);
        form.add(nameField, 1, 0);

        form.add(new Label("Бренд:"), 0, 1);
        form.add(brandField, 1, 1);

        form.add(new Label("Ціна:"), 0, 2);
        form.add(priceField, 1, 2);

        form.add(new Label("Кількість:"), 0, 3);
        form.add(quantityField, 1, 3);

        form.add(new Label("Розмір:"), 0, 4);
        form.add(sizeBox, 1, 4);

        form.add(new Label("Тип одягу:"), 0, 5);
        form.add(typeBox, 1, 5);

        Button addButton = new Button("Додати товар");
        addButton.setMaxWidth(Double.MAX_VALUE);
        addButton.setOnAction(event -> addClothes());

        form.add(addButton, 1, 6);

        VBox leftPanel = new VBox(10);
        leftPanel.setPadding(new Insets(15));
        leftPanel.getChildren().addAll(
                new Label("Список товарів:"),
                clothesList
        );
        VBox.setVgrow(clothesList, Priority.ALWAYS);
        leftPanel.setPrefWidth(430);

        Label uuidLabel = new Label("Пошук товару за UUID:");

        uuidField.setPromptText("Введіть UUID товару");

        Button searchButton = new Button("Знайти");
        searchButton.setOnAction(event -> searchByUuid());

        HBox searchPanel = new HBox(10, uuidField, searchButton);

        detailsArea.setEditable(false);
        detailsArea.setWrapText(true);
        detailsArea.setPromptText(
                "Тут відображатиметься інформація про товар...");
        detailsArea.setPrefRowCount(8);

        VBox rightPanel = new VBox(
                10,
                uuidLabel,
                searchPanel,
                new Label("Інформація про товар:"),
                detailsArea
        );
        rightPanel.setPadding(new Insets(15));
        VBox.setVgrow(detailsArea, Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setTop(form);
        root.setLeft(leftPanel);
        root.setCenter(rightPanel);

        refreshList();

        Scene scene = new Scene(root, 950, 600);
        stage.setScene(scene);
        stage.show();
    }

    private void addClothes() {
        try {
            String name = nameField.getText().trim();
            String brand = brandField.getText().trim();

            double price = Double.parseDouble(
                    priceField.getText().trim().replace(',', '.'));

            int quantity = Integer.parseInt(
                    quantityField.getText().trim());

            ClothingSize size = sizeBox.getValue();
            ClothingType type = typeBox.getValue();

            Clothes clothes = createClothes(
                    name, size, type, price, brand, quantity);

            store.addNewClothes(clothes, quantity);

            refreshList();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Успіх",
                    "Товар успішно додано до магазину!"
            );

            nameField.clear();
            brandField.clear();
            priceField.clear();
            quantityField.clear();

        } catch (NumberFormatException e) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Помилка введення",
                    "Перевірте правильність ціни та кількості."
            );
        } catch (IllegalArgumentException e) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Помилка",
                    e.getMessage()
            );
        }
    }

    private Clothes createClothes(
            String name,
            ClothingSize size,
            ClothingType type,
            double price,
            String brand,
            int quantity) {

        return switch (type) {
            case TROUSERS -> new Pants(
                    name, size, price, brand, quantity, 80, 100);

            case SHIRT -> new Shirts(
                    name, size, price, brand, quantity, "довгий", 40);

            case JACKET -> new Jacket(
                    name, size, price, brand, quantity, "зима", false);

            case SHOES -> new Shoes(
                    name, size, price, brand, quantity, 42, "Шкіра");

            default -> new BasicClothes(
                    name, size, type, price, brand, quantity);
        };
    }

    private void refreshList() {
        clothesList.getItems().clear();

        for (Clothes clothes : store.getClothesList()) {
            String item = clothes.getName()
                    + " | " + clothes.getType()
                    + " | UUID: " + clothes.getUuid();

            clothesList.getItems().add(item);
        }
    }

    private void searchByUuid() {
        try {
            Clothes clothes = store.searchByUuid(
                    uuidField.getText());

            if (clothes == null) {
                detailsArea.setText("Товар із таким UUID не знайдено.");
                return;
            }

            detailsArea.setText(
                    clothes.toString()
                    + "\nUUID: " + clothes.getUuid()
            );

        } catch (IllegalArgumentException e) {
            detailsArea.setText(e.getMessage());
        }
    }

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}