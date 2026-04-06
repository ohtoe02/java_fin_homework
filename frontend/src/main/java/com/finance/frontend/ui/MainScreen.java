package com.finance.frontend.ui;

import com.finance.frontend.client.ApiClient;
import com.finance.frontend.dto.TransactionDto;
import com.finance.frontend.dto.TransactionSummaryDto;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.List;

public class MainScreen {
    private final Stage stage;
    private final Runnable onLogout;
    private final Runnable onAdminPanel;

    private TableView<TransactionDto> table;
    private Label summaryLabel;

    public MainScreen(Stage stage, Runnable onLogout, Runnable onAdminPanel) {
        this.stage = stage;
        this.onLogout = onLogout;
        this.onAdminPanel = onAdminPanel;
    }

    public void show() {
        BorderPane layout = new BorderPane();
        
        // Top menu
        HBox topMenu = new HBox(10);
        topMenu.setPadding(new Insets(10));
        topMenu.setStyle("-fx-background-color: #f0f0f0;");
        
        Label welcome = new Label("Привет, " + Session.getCurrentUser().getUsername());
        Button refreshBtn = new Button("Обновить");
        Button addBtn = new Button("Добавить операцию");
        Button logoutBtn = new Button("Выйти");
        
        topMenu.getChildren().addAll(welcome, refreshBtn, addBtn, logoutBtn);
        
        if (Session.isAdmin()) {
            Button adminBtn = new Button("Админ-панель");
            adminBtn.setOnAction(e -> onAdminPanel.run());
            topMenu.getChildren().add(adminBtn);
        }

        layout.setTop(topMenu);

        // Center Table
        table = new TableView<>();
        
        TableColumn<TransactionDto, String> dateCol = new TableColumn<>("Дата");
        dateCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDate().toString()));
        dateCol.setPrefWidth(100);
        
        TableColumn<TransactionDto, String> typeCol = new TableColumn<>("Тип");
        typeCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getType().toString()));
        typeCol.setPrefWidth(100);

        TableColumn<TransactionDto, String> catCol = new TableColumn<>("Категория");
        catCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategoryName()));
        catCol.setPrefWidth(150);

        TableColumn<TransactionDto, String> sumCol = new TableColumn<>("Сумма");
        sumCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getAmount().toString()));
        sumCol.setPrefWidth(100);

        TableColumn<TransactionDto, String> descCol = new TableColumn<>("Описание");
        descCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDescription()));
        descCol.setPrefWidth(200);

        table.getColumns().addAll(dateCol, typeCol, catCol, sumCol, descCol);
        
        // Bottom summary
        summaryLabel = new Label("Загрузка сводки...");
        summaryLabel.setPadding(new Insets(10));
        summaryLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        VBox centerBox = new VBox(10, table, summaryLabel);
        centerBox.setPadding(new Insets(10));
        layout.setCenter(centerBox);

        // Events
        refreshBtn.setOnAction(e -> reloadData());
        logoutBtn.setOnAction(e -> onLogout.run());
        addBtn.setOnAction(e -> {
            new TransactionDialog(stage, this::reloadData).showAndWait();
        });

        Scene scene = new Scene(layout, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Финансы - Мои операции");

        reloadData();
    }

    private void reloadData() {
        try {
            TransactionDto[] array = ApiClient.getInstance().get("/transactions", TransactionDto[].class);
            List<TransactionDto> list = Arrays.asList(array);
            table.setItems(FXCollections.observableArrayList(list));

            TransactionSummaryDto summary = ApiClient.getInstance().get("/transactions/summary", TransactionSummaryDto.class);
            summaryLabel.setText(String.format("Доходы: %s | Расходы: %s | Баланс: %s", 
                summary.getTotalIncome(), summary.getTotalExpense(), summary.getBalance()));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
