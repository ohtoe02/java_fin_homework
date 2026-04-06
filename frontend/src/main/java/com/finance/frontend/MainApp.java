package com.finance.frontend;

import com.finance.frontend.ui.AdminScreen;
import com.finance.frontend.ui.AuthScreen;
import com.finance.frontend.ui.MainScreen;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    
    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        showAuthScreen();
        primaryStage.show();
    }

    private void showAuthScreen() {
        new AuthScreen(primaryStage, this::showMainScreen).show();
    }

    private void showMainScreen() {
        new MainScreen(primaryStage, this::showAuthScreen, this::showAdminScreen).show();
    }

    private void showAdminScreen() {
        new AdminScreen(primaryStage, this::showMainScreen).show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
