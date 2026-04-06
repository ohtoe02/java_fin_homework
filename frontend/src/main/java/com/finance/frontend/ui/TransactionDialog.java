package com.finance.frontend.ui;

import com.finance.frontend.client.ApiClient;
import com.finance.frontend.dto.CategoryDto;
import com.finance.frontend.dto.OperationType;
import com.finance.frontend.dto.TransactionDto;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

public class TransactionDialog {
    private final Stage parentStage;
    private final Runnable onSuccess;

    public TransactionDialog(Stage parentStage, Runnable onSuccess) {
        this.parentStage = parentStage;
        this.onSuccess = onSuccess;
    }

    public void showAndWait() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.initOwner(parentStage);
        dialog.setTitle("Добавить транзакцию");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        TextField amountField = new TextField();
        grid.addRow(0, new Label("Сумма:"), amountField);

        DatePicker datePicker = new DatePicker(LocalDate.now());
        grid.addRow(1, new Label("Дата:"), datePicker);

        ComboBox<OperationType> typeBox = new ComboBox<>(FXCollections.observableArrayList(OperationType.values()));
        typeBox.getSelectionModel().selectFirst();
        grid.addRow(2, new Label("Тип:"), typeBox);

        ComboBox<CategoryDto> categoryBox = new ComboBox<>();
        try {
            CategoryDto[] cats = ApiClient.getInstance().get("/categories", CategoryDto[].class);
            categoryBox.setItems(FXCollections.observableArrayList(Arrays.asList(cats)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        categoryBox.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(CategoryDto item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });
        categoryBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(CategoryDto item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });
        grid.addRow(3, new Label("Категория:"), categoryBox);

        TextField descField = new TextField();
        grid.addRow(4, new Label("Описание:"), descField);

        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");
        grid.add(errorLabel, 0, 5, 2, 1);

        Button submitBtn = new Button("Сохранить");
        submitBtn.setOnAction(e -> {
            try {
                if (categoryBox.getValue() == null) {
                    errorLabel.setText("Выберите категорию!");
                    return;
                }
                TransactionDto dto = TransactionDto.builder()
                        .amount(new BigDecimal(amountField.getText()))
                        .date(datePicker.getValue())
                        .type(typeBox.getValue())
                        .categoryId(categoryBox.getValue().getId())
                        .description(descField.getText())
                        .build();
                ApiClient.getInstance().post("/transactions", dto, TransactionDto.class);
                onSuccess.run();
                dialog.close();
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
            }
        });
        grid.add(submitBtn, 1, 6);

        Scene scene = new Scene(grid, 350, 300);
        dialog.setScene(scene);
        dialog.showAndWait();
    }
}
