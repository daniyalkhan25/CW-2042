package com.comp2042.controller;

import java.awt.Point;
import java.util.List;
import java.util.Random;

import com.comp2042.model.BlueCoin;
import com.comp2042.model.Coin;
import com.comp2042.model.CoinFactory;
import com.comp2042.model.Direction;
import com.comp2042.model.DoubleCoin;
import com.comp2042.model.Game;
import com.comp2042.model.KeyQueue;
import com.comp2042.model.Obstacle;
import com.comp2042.model.RainbowCoin;
import com.comp2042.model.SilverCoin;
import com.comp2042.model.Snake;
import com.comp2042.view.GameView;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Runs the game loop: moves the snake on a timer, handles coins, bonuses,
 * level-ups, sounds and key presses, and tells the view what to draw.
 */
public class GameController {
    private Snake snek;
    private Coin coin;
    private GameView gameView;
    private Game game;
    private Stage stage;
    private final AudioClip coinSound = new AudioClip(getClass().getResource("/resources/views/res/coinSound.wav").toExternalForm());
        private final AudioClip wallHitSound = new AudioClip(getClass().getResource("/resources/views/res/wallHit.wav").toExternalForm());
    private Obstacle obstacle;

    /** The direction the snake is moving now; lastKey is the one before (used to draw corners). */
    public static Direction key = Direction.LEFT;
    public static Direction lastKey = Direction.LEFT;
    private final KeyQueue keyQueue = new KeyQueue(Direction.LEFT);
    private final CoinFactory coinFactory = new CoinFactory();


    /** Sets up the game loop for a new game; the snake starts facing left. */
    public GameController(Snake snek, Coin coin, Game game, GameView gameView, Obstacle obstacle, Stage stage) {
        key = Direction.LEFT;
        lastKey = Direction.LEFT;
        this.snek = snek;
        this.coin = coin;
        this.gameView = gameView;
        this.game = game;
        this.stage = stage;

        stage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        stage.setFullScreenExitHint("Press - or ESC to exit full screen");


        this.obstacle = obstacle;
        animation.setCycleCount(Animation.INDEFINITE);
        animation.setRate(game.getSpeed());
    }

    private void stopAnimation() {
        animation.stop();
    }

    private final Timeline animation = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
        if (snek.getDead()) {
            stopAnimation();
            return;
        } else {

            Direction next = keyQueue.next();
            if (next != key){
                lastKey = key;
                key = next;
                gameView.turnDir(snek);
            }

            snek.move(key);
            if (snek.hitObstacle()) {
                wallHitSound.play();
            }
            game.getDoublePoints().tick();
            game.getCombo().tick();

            if (!snek.getDead() && snek.ateCoin(coin)) {
                if (game.getCombo().hit()) {
                    gameView.showComboPop(game.getCombo().getMultiplier());
                }
                powerCoin();
                game.incScore();
                if (game.gameWon()) {
                    gameView.drawGrid(coin, snek, obstacle);
                    gameView.gameWon();
                    gameView.updateScoreLabel();
                    stopAnimation();
                    return;
                }
                if (game.levelComplete() && game.hasNextLevel()) {
                    game.nextLevel();
                    startLevel();
                    return;
                }
                newCoin();
            }

            if (!snek.getDead() || snek.hitSelf()) {
                gameView.drawGrid(coin, snek, obstacle);
            }

            gameView.gameWon();
            gameView.gameOver(snek);
            gameView.updateScoreLabel();
        }
    }));

    /** Handles keys: arrows to move, P to pause, Tab to restart, + / - for fullscreen, Esc to leave fullscreen or return to the menu. */
    public void handle(KeyEvent event) {
        if (event.getCode().isArrowKey() && !snek.getDead() && !game.gameWon()) {
            animation.play();
            gameView.hideLevelBanner();
        }

        keyQueue.add(Direction.fromKey(event.getCode()));

        if (event.getCode().equals(KeyCode.P)) {
            if (animation.getStatus() == Animation.Status.RUNNING){
                animation.pause();
            }
            else if (!snek.getDead() && !game.gameWon()){
                animation.play();
            }

            
        }

        if (event.getCode().equals(KeyCode.TAB)) {
            reset();
            gameView.updateScoreLabel();
        }

        if (event.getCode().equals(KeyCode.PLUS) || event.getCode().equals(KeyCode.EQUALS)) {
            gameView.scaleToFullscreen(true, stage, obstacle, snek, coin);
            gameView.gameOverLabel.setStyle("-fx-font-size: 50;");
            gameView.gameWonLabel.setStyle("-fx-font-size: 50;");
            gameView.scoreLabel.setStyle("-fx-font-size: 20;");
        }

        if (event.getCode().equals(KeyCode.MINUS)) {
            exitFullscreen();

            
        }


        if (event.getCode().equals(KeyCode.ESCAPE)) {
            if (stage.isFullScreen()){
                exitFullscreen();
                return;
            }
            animation.stop();
            MainMenuController mainMenuController = new MainMenuController();
            mainMenuController.getViewManager().getPrimaryStage().show();
            mainMenuController.getViewManager().getGameStage().close();
        }
    }

    private void exitFullscreen() {
        gameView.scaleToFullscreen(false, stage, obstacle, snek, coin);
        gameView.gameOverLabel.setStyle("-fx-font-size: 15;");
        gameView.gameWonLabel.setStyle("-fx-font-size: 15;");
        gameView.scoreLabel.setStyle("-fx-font-size: 15;");

    }

    private void reset() {
        animation.jumpTo(Duration.ZERO);
        game.resetScore();
        startLevel();
    }

    private void startLevel() {
        animation.stop();
        obstacle.reset();
        snek = new Snake(game.getWidth(), game.getHeight(), game.isNoBorder(), obstacle);
        snek.setSkin(game.getSkin());

        List<Point> walls = game.getLevel().getWalls();
        obstacle.addAll(walls);
        game.decMaxScore(walls.size());
        coin = new Coin(game.getWidth(), game.getHeight(), snek, obstacle);

        animation.setRate(game.getSpeed());
        key = Direction.LEFT;
        lastKey = Direction.LEFT;
        keyQueue.reset(Direction.LEFT);
        gameView.clearTurns();

        gameView.gameWon();
        gameView.gameOver(snek);
        gameView.updateScoreLabel();
        gameView.showLevelBanner();
        gameView.drawGrid(coin, snek, obstacle);
    }

    private void powerCoin() {
        coinSound.play();
        animation.setRate(game.getSpeed());
        snek.ignoreBorders(false);
        if (coin.getClass().equals(RainbowCoin.class)) {
            RainbowCoin tempCoin = (RainbowCoin) coin;
            animation.setRate(game.getSpeed() + tempCoin.getSpeedBonus());
        } else if (coin.getClass().equals(SilverCoin.class)){
            Random rnd = new Random();
            obstacle.newObstacles(snek, coin, rnd.nextInt(game.getWidth() * game.getHeight()/ 20) +3);
            game.decMaxScore(obstacle.getObstacles().size());
        } else if (coin.getClass().equals(BlueCoin.class)) {
            snek.ignoreBorders(true);
        }
        game.addPoints(coin.getPoints());
        if (coin.getClass().equals(DoubleCoin.class)) {
            game.getDoublePoints().activate();
        }
    }

    private void newCoin() {
        coin = coinFactory.create(game.getWidth(), game.getHeight(), snek, obstacle, game.isPowerUp());
    }
}
