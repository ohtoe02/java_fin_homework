package com.finance.frontend.ui;

import com.finance.frontend.client.ApiClient;
import com.finance.frontend.dto.RegistrationDto;
import com.finance.frontend.dto.UserDto;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AuthScreen {
    private final Stage stage;
    private final Runnable onLoginSuccess;

    public AuthScreen(Stage stage, Runnable onLoginSuccess) {
        this.stage = stage;
        this.onLoginSuccess = onLoginSuccess;
    }

    public void show() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("Вход в систему");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Логин");
        usernameField.setMaxWidth(200);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Пароль");
        passwordField.setMaxWidth(200);

        Label errorLabel = new Label();
        errorLabel.setWrapText(true);
        errorLabel.setMaxWidth(250);

        Button loginButton = new Button("Войти");
        loginButton.setMaxWidth(200);
        loginButton.setOnAction(e -> {
            try {
                ApiClient.getInstance().setCredentials(usernameField.getText(), passwordField.getText());
                UserDto currentUser = ApiClient.getInstance().get("/auth/login", UserDto.class);
                Session.setCurrentUser(currentUser);
                onLoginSuccess.run();
            } catch (Exception ex) {
                errorLabel.setStyle("-fx-text-fill: red;");
                errorLabel.setText("Ошибка входа: " + ex.getMessage());
                ApiClient.getInstance().clearCredentials();
            }
        });

        Button registerButton = new Button("Регистрация");
        registerButton.setMaxWidth(200);
        registerButton.setOnAction(e -> {
            try {
                RegistrationDto dto = new RegistrationDto();
                dto.setUsername(usernameField.getText());
                dto.setPassword(passwordField.getText());
                
                ApiClient.getInstance().clearCredentials(); // Try as anonymous
                ApiClient.getInstance().post("/auth/register", dto, UserDto.class);
                
                errorLabel.setStyle("-fx-text-fill: green;");
                errorLabel.setText("Успешно зарегистрировано! Теперь войдите.");
            } catch (Exception ex) {
                errorLabel.setStyle("-fx-text-fill: red;");
                errorLabel.setText("Ошибка регистрации: " + ex.getMessage());
            }
        });

        layout.getChildren().addAll(title, usernameField, passwordField, loginButton, registerButton, errorLabel);
        
        Scene scene = new Scene(layout, 400, 300);
        stage.setScene(scene);
        stage.setTitle("Финансы - Вход");
    }
}
