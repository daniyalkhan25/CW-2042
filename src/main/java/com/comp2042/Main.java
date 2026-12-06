package com.comp2042;

import com.comp2042.view.ViewManager;

import javafx.application.Application;
import javafx.stage.Stage;

/** Starts the JavaFX application and opens the main menu. */
public class Main extends Application {

    private static ViewManager viewManager;

    /** Opens the main menu in the first window. */
    @Override
    public void start(Stage primaryStage) {
        viewManager = new ViewManager(primaryStage);
        viewManager.initalizeMainMenu();
    }

    public static void main(String[] args) {
        launch(args);
    }

    /** @return the ViewManager that switches between the menu and game windows */
    public static ViewManager getViewManager() {
        return viewManager;
    }
}
