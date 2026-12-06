package com.comp2042.controller;

import com.comp2042.Main;
import com.comp2042.model.Coin;
import com.comp2042.model.Game;
import com.comp2042.model.Obstacle;
import com.comp2042.model.Skin;
import com.comp2042.model.Snake;
import com.comp2042.view.GameView;
import com.comp2042.view.MenuView;
import com.comp2042.view.ViewManager;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


/**
 * Controls the main menu: the skin, difficulty and power-up options,
 * and the Start and Quit buttons. Start builds the game screen.
 */
public class MainMenuController {

    private static final int X_VALUE = 20;
    private static final int Y_VALUE = 20;

    private Scene gameScene;

    private ViewManager viewManager = Main.getViewManager();

    @FXML
    private AnchorPane menuRoot;

    private final MenuView menuView = new MenuView();
    private Skin skin = Skin.CLASSIC;

    private static final char[] DIFFICULTIES = {'E', 'N', 'H'};
    private static final String[] DIFFICULTY_NAMES = {"Easy", "Normal", "Hard"};
    private int difficultyIndex = 1;
    private boolean powerUps = true;

    @FXML
    private Label skinValue;
    @FXML
    private Label difficultyValue;
    @FXML
    private Label powerUpValue;

    /** Called by JavaFX after the menu loads: adds the background, title and snake preview. */
    @FXML
    public void initialize() {
        menuView.decorate(menuRoot);
        showOptions();
    }

    /** Shows the previous snake skin. */
    @FXML
    public void handleSkinPrevious() {
        skin = skin.previous();
        showOptions();
    }

    /** Shows the next snake skin. */
    @FXML
    public void handleSkinNext() {
        skin = skin.next();
        showOptions();
    }

    /** Switches to the easier difficulty, wrapping round from Easy to Hard. */
    @FXML
    public void handleDifficultyPrevious() {
        difficultyIndex = (difficultyIndex + DIFFICULTIES.length - 1) % DIFFICULTIES.length;
        showOptions();
    }

    /** Switches to the harder difficulty, wrapping round from Hard to Easy. */
    @FXML
    public void handleDifficultyNext() {
        difficultyIndex = (difficultyIndex + 1) % DIFFICULTIES.length;
        showOptions();
    }

    /** Turns special coins on or off. */
    @FXML
    public void handlePowerUpToggle() {
        powerUps = !powerUps;
        showOptions();
    }

    /** Closes the game. */ 
    @FXML
    public void handleQuit() {
        Platform.exit();
    }

    /** Updates the option labels and the snake preview to match the current choices. */
    private void showOptions() {
        skinValue.setText(skin.getDisplayName());
        difficultyValue.setText(DIFFICULTY_NAMES[difficultyIndex]);
        powerUpValue.setText(powerUps ? "On" : "Off");
        menuView.showSkin(skin);
    }


    /** Starts a new game with the chosen skin, difficulty and power-up setting. */
    public void handleStart() {
        viewManager.initGameStage();

        Stage gameStage = viewManager.getGameStage();
        launchSnake(gameStage);
        gameStage.setScene(gameScene);
        viewManager.getPrimaryStage().close();
        gameStage.show();
    }

    private void launchSnake(Stage gameStage) {
        Game game = new Game(X_VALUE, Y_VALUE, powerUps, DIFFICULTIES[difficultyIndex]);
        game.setSkin(skin);
        Obstacle obstacle = new Obstacle(game.getWidth(), game.getHeight());
        obstacle.addAll(game.getLevel().getWalls());
        game.decMaxScore(game.getLevel().getWalls().size());
        Snake snek = new Snake(game.getWidth(), game.getHeight(), game.isNoBorder(), obstacle);
        snek.setSkin(game.getSkin());
        Coin coin = new Coin(game.getWidth(), game.getHeight(), snek, obstacle);

        GameView gameView = new GameView(game);
        GameController controller = new GameController(snek, coin, game, gameView, obstacle, gameStage);

        StackPane gamePane = new StackPane();
        gameScene = new Scene(gamePane, game.getWidth() * game.getMultiplier(), game.getHeight() * game.getMultiplier());

        gameScene.setOnKeyPressed(controller::handle);

        gameView.makeScene(gameScene, snek, coin, obstacle);
        gamePane.getChildren().addAll(gameView.gridCanvas, gameView.gameOverLabel, gameView.gameWonLabel, gameView.scoreLabel, gameView.levelLabel, gameView.comboLabel);
        gamePane.setPadding(new Insets(20));
        StackPane.setAlignment(gameView.gameOverLabel, Pos.CENTER);
        StackPane.setAlignment(gameView.gameWonLabel, Pos.CENTER);
        StackPane.setAlignment(gameView.scoreLabel, Pos.TOP_LEFT);

    }

    public ViewManager getViewManager() {
        return viewManager;
    }
}
