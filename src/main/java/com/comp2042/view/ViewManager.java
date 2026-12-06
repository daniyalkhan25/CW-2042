package com.comp2042.view;

import java.io.IOException;

import com.comp2042.Main;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/** Manages the windows: shows the main menu and creates the game window. */
public class ViewManager {

    private final Stage primaryStage;
    private AnchorPane root;

    private Stage gameStage;

    private Image snakeLogo = new Image("resources/views/res/SnakeLogoWhite.png");

    public ViewManager (Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    /** Loads MainMenu.fxml and shows it; if it fails, shows an error and closes. */
    public void initalizeMainMenu() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Main.class.getResource("/resources/views/MainMenu.fxml"));
            root = loader.load();
        } catch (IOException | IllegalStateException exception) {
            showLoadError(exception);
            return;
        }

        Scene mainScene = new Scene(root);

        primaryStage.setScene(mainScene);
        primaryStage.setResizable(false);
        primaryStage.getIcons().add(snakeLogo);
        primaryStage.setTitle("Snake Game");
        primaryStage.show();
    }

    private void showLoadError(Exception exception) {
        Alert alert = new Alert(Alert.AlertType.ERROR, "Could not load the main menu:\n" + exception.getMessage());
        alert.setHeaderText("Snake Game failed to start");
        alert.showAndWait();
        Platform.exit();
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    /** Creates the window the game is played in. */
    public void initGameStage() {
        gameStage = new Stage();
        gameStage.setTitle("Snake Game");
        gameStage.getIcons().add(snakeLogo);
        gameStage.setResizable(false);
    }

    public Stage getGameStage() {
        return gameStage;
    }
}
