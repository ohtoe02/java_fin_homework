package com.finance.frontend.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AdminScreen {
    private final Stage stage;
    private final Runnable onBack;

    public AdminScreen(Stage stage, Runnable onBack) {
        this.stage = stage;
        this.onBack = onBack;
    }

    public void show() {
        VBox layout = new VBox(20);
        layout.setPadding(new Insets(20));

        Label title = new Label("Панель Администратора");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button backBtn = new Button("Вернуться в приложение");
        backBtn.setOnAction(e -> onBack.run());

        Label info = new Label("(Здесь будет таблица пользователей и управление категориями - для учебного проекта пока заглушка, но доступ есть!)");
        info.setWrapText(true);

        layout.getChildren().addAll(title, backBtn, info);

        Scene scene = new Scene(layout, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Финансы - Администратор");
    }
}
