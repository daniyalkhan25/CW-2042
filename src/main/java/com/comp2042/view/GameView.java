package com.comp2042.view;

import java.awt.Point;

import com.comp2042.controller.GameController;
import com.comp2042.model.Coin;
import com.comp2042.model.Direction;
import com.comp2042.model.Game;
import com.comp2042.model.Level;
import com.comp2042.model.Obstacle;
import com.comp2042.model.Snake;

import javafx.animation.PauseTransition;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;


/**
 * Draws the game board (background, decorations, walls, coin and snake)
 * and the on-screen labels: score, level banner, combo pop, game over and win.
 */
public class GameView {

    public Canvas gridCanvas;
    public GraphicsContext gc;

    public Label gameOverLabel;
    public Label gameWonLabel;
    public Label scoreLabel;
    public Label levelLabel;
    public Label comboLabel;
    private final PauseTransition comboTimer = new PauseTransition(Duration.seconds(1));
    private boolean gameOverVis = false;
    private boolean gameWonVis = false;

    private Game game;
    private double initX;
    private double initY;
    private double fullScale = 1;
    private boolean fullsize = false;
    private int[][] turnArray;

     /** @param game the game whose state is drawn */
    public GameView(Game game) {
        this.game = game;
        clearTurns();
    }

    /** Forgets every corner the snake has turned, used when a level starts. */
    public final void clearTurns() {
        turnArray = new int[game.getWidth()][game.getHeight()];
    }


    /** Creates the canvas and all labels for the game screen and draws the first frame. */
    public void makeScene(Scene scene, Snake snek, Coin coin, Obstacle obstacle) {
        Scene gameScene = scene;
        gridCanvas = new Canvas(gameScene.getWidth(), gameScene.getHeight());
        initX = scene.getWidth();
        initY = scene.getHeight();
        gc = gridCanvas.getGraphicsContext2D();
        drawGrid(coin, snek, obstacle);

        gameOverLabel = new Label("GAME OVER");
        gameOverLabel.setId("gameOverLabel");
        String css = "resources/views/styling.css";
        gameOverLabel.getStylesheets().add(css);
        gameOverLabel.setVisible(false);

        gameWonLabel = new Label("YOU WON!");
        gameWonLabel.setId("gameWonLabel");
        gameWonLabel.getStylesheets().add(css);
        gameWonLabel.setVisible(false);

        scoreLabel = new Label("Score: " + game.getScorePoints());
        scoreLabel.setId("scoreLabel");
        scoreLabel.getStylesheets().add(css);
        scoreLabel.setVisible(true);
        updateScoreLabel();
        
        levelLabel = new Label();
        levelLabel.setId("levelLabel");
        levelLabel.getStylesheets().add(css);
        comboLabel = new Label();
        comboLabel.setId("comboLabel");
        comboLabel.getStylesheets().add(css);
        comboLabel.setVisible(false);
        comboTimer.setOnFinished(e -> comboLabel.setVisible(false));
        showLevelBanner();
    }

    /** Switches fullscreen on or off and scales the board to fit the screen. */
    public void scaleToFullscreen(boolean fullScreen, Stage primaryStage, Obstacle obstacle, Snake snek, Coin coin) {
        primaryStage.setFullScreen(fullScreen);

        double xScaling = Screen.getPrimary().getVisualBounds().getHeight() / initY;
        double yScaling = Screen.getPrimary().getVisualBounds().getWidth() / initX;

        if (fullScreen && !fullsize) {
            if (xScaling < yScaling) {
                fullScale = xScaling;
            } else {
                fullScale = yScaling;
            }
            gridCanvas.setWidth(gridCanvas.getWidth() * fullScale);
            gridCanvas.setHeight(gridCanvas.getHeight() * fullScale);
            fullsize = true;
        } else if (!fullScreen) {
            fullScale = 1;
            gridCanvas.setWidth(initX);
            gridCanvas.setHeight(initY);
            fullsize = false;
        }

        drawGrid(coin, snek, obstacle);
    }

    /** Redraws the whole board: floor, decorations, walls, coin and snake. */
    public void drawGrid(Coin coin, Snake snek, Obstacle obstacle) {
        Level.Theme theme = game.getLevel().getTheme();
        double cell = game.getMultiplier() * fullScale;

        drawBackground(theme, cell);
        for (Point point : game.getLevel().getDecorations(game.getWidth(), game.getHeight())) {
            drawDecoration(theme.decor(), point.x * cell, point.y * cell, cell);
        }
        for (Point point : obstacle.getObstacles()) {
            drawWall(theme, point.x * cell, point.y * cell, cell);
        }


        gc.drawImage(coin.getImage(), (coin.getPos().x * game.getMultiplier()) * fullScale, (coin.getPos().y * game.getMultiplier()) * fullScale, game.getMultiplier() * fullScale - 3 * fullScale, game.getMultiplier() * fullScale - 3 * fullScale);

        int bodyIndex = 0;
        for (Point point : snek.getBody()) {
            drawBody(snek, point, bodyIndex);
            bodyIndex++;
        }

        drawHead(snek);
    }

    private void drawBackground(Level.Theme theme, double cell) {
        gc.setFill(theme.background());
        gc.fillRect(0, 0, gridCanvas.getWidth(), gridCanvas.getHeight());

        gc.setFill(theme.backgroundAlt());
        for (int x = 0; x < game.getWidth(); x++) {
            for (int y = 0; y < game.getHeight(); y++) {
                if ((x + y) % 2 == 1) {
                    gc.fillRect(x * cell, y * cell, cell, cell);
                }
            }
        }
    }

    private void drawWall(Level.Theme theme, double x, double y, double cell) {
        double edge = cell / 8;

        if (theme.style() == Level.WallStyle.WATER) {
            gc.setFill(theme.wall());
            gc.fillRect(x, y, cell, cell);
            gc.setStroke(theme.wallLight());
            gc.setLineWidth(edge);
            gc.beginPath();
            gc.moveTo(x + cell * 0.15, y + cell * 0.5);
            gc.quadraticCurveTo(x + cell * 0.325, y + cell * 0.3, x + cell * 0.5, y + cell * 0.5);
            gc.quadraticCurveTo(x + cell * 0.675, y + cell * 0.7, x + cell * 0.85, y + cell * 0.5);
            gc.stroke();
            return;
        }

        double gap = cell / 20;
        double size = cell - 2 * gap;
        double arc = cell / 4;

        gc.setFill(theme.wallDark());
        gc.fillRoundRect(x + gap, y + gap, size, size, arc, arc);

        gc.setFill(theme.wall());
        gc.fillRoundRect(x + gap, y + gap, size, size - edge, arc, arc);

        gc.setFill(theme.wallLight());
        gc.fillRoundRect(x + gap + edge, y + gap + edge / 2, size - 2 * edge, edge, edge, edge);
    }


    private static final String[] FLOWER = {"..p..", ".ppp.", "ppypp", ".ppp.", "..p.."};
    private static final String[] STARFISH = {"..o..", "oOOOo", ".oOo.", ".o.o."};
    private static final String[] CACTUS = {"..K..", "k.K..", "kkK.k", "..Kkk", "..K..", "..k.."};
    private static final String[] SNOWFLAKE = {"..C..", "c.C.c", ".cCc.", "CCCCC", ".cCc.", "c.C.c", "..C.."};

    /** Draws a small pixel-art decoration in the middle of a floor square. It is only for looks. */
    private void drawDecoration(Level.Decor decor, double x, double y, double cell) {
        String[] rows;
        switch (decor) {
            case FLOWER:   rows = FLOWER; break;
            case STARFISH: rows = STARFISH; break;
            case CACTUS:   rows = CACTUS; break;
            default:       rows = SNOWFLAKE; break;
        }
        double p = cell / 10;
        double startX = x + (cell - rows[0].length() * p) / 2;
        double startY = y + (cell - rows.length * p) / 2;
        for (int r = 0; r < rows.length; r++) {
            for (int c = 0; c < rows[r].length(); c++) {
                char ch = rows[r].charAt(c);
                if (ch != '.') {
                    gc.setFill(decorColour(ch));
                    gc.fillRect(startX + c * p, startY + r * p, p, p);
                }
            }
        }
    }

    /** Returns the colour for one letter of a decoration pattern (see-through so it stays subtle). */
    private Color decorColour(char ch) {
        switch (ch) {
            case 'p': return Color.rgb(242, 140, 177, 0.75);
            case 'y': return Color.rgb(255, 214, 90, 0.85);
            case 'o': return Color.rgb(240, 140, 90, 0.8);
            case 'O': return Color.rgb(255, 190, 130, 0.8);
            case 'k': return Color.rgb(92, 160, 80, 0.8);
            case 'K': return Color.rgb(140, 200, 110, 0.8);
            case 'c': return Color.rgb(180, 240, 255, 0.45);
            default:  return Color.rgb(230, 250, 255, 0.6);
        }
    }

    

    

    private void drawHead(Snake snek) {
        snek.getImageViewHead().setRotate(snek.getSnakeDir());
        SnapshotParameters params = new SnapshotParameters();
        params.setFill(Color.TRANSPARENT);
        Image rotatedImage = snek.getImageViewHead().snapshot(params, null);
        gc.drawImage(rotatedImage, (snek.getHead().x * game.getMultiplier()) * fullScale, (snek.getHead().y * game.getMultiplier()) * fullScale, game.getMultiplier() * fullScale, game.getMultiplier() * fullScale);
    }

    private void drawBody(Snake snek, Point point, int index) {
        Image rotatedImage;
        if (snek.getBody().size() <= 1) {
            snek.getImageViewTail().setRotate(snek.getSnakeDir());
            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            rotatedImage = snek.getImageViewTail().snapshot(params, null);
        } else if (index == 0) {
            int dx = snek.getBody().get(1).x - snek.getBody().get(0).x;
            int dy = snek.getBody().get(1).y - snek.getBody().get(0).y;

            if (dx > 1) dx = -1;
            if (dx < -1) dx = 1;
            if (dy > 1) dy = -1;
            if (dy < -1) dy = 1;

            int rotateTail;
            if (dy == -1) {
                rotateTail = 0;
            } else if (dy == 1) {
                rotateTail = 180;
            } else if (dx == -1) {
                rotateTail = 270;
            } else {
                rotateTail = 90;
            }

            snek.getImageViewTail().setRotate(rotateTail);
            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            rotatedImage = snek.getImageViewTail().snapshot(params, null);
        } else if (index > 0 && (turnArray[(int) snek.getBody().get(index).getX()][(int) snek.getBody().get(index).getY()] != 0)) {
            snek.getImageViewTurn().setRotate(90 * turnArray[(int) snek.getBody().get(index).getX()][(int) snek.getBody().get(index).getY()]);
            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            rotatedImage = snek.getImageViewTurn().snapshot(params, null);
        } else {
            snek.getImageViewBody().setRotate(snek.getBodyDir(index));
            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            rotatedImage = snek.getImageViewBody().snapshot(params, null);
        }

        if (turnArray[(int) snek.getBody().get(0).getX()][(int) snek.getBody().get(0).getY()] != 0) {
            turnArray[(int) snek.getBody().get(0).getX()][(int) snek.getBody().get(0).getY()] = 0;
        }

        gc.drawImage(rotatedImage, (point.x * game.getMultiplier()) * fullScale, (point.y * game.getMultiplier()) * fullScale, game.getMultiplier() * fullScale, game.getMultiplier() * fullScale);
    }

        /** Remembers which way the snake turned at the head so a corner sprite is drawn there. */
        public void turnDir(Snake snek) {
        if ((GameController.lastKey == Direction.LEFT && GameController.key == Direction.UP) || (GameController.lastKey == Direction.DOWN && GameController.key == Direction.RIGHT)) {
            turnArray[(int) snek.getHead().getX()][(int) snek.getHead().getY()] = 2;
        } else if ((GameController.lastKey == Direction.LEFT && GameController.key == Direction.DOWN) || (GameController.lastKey == Direction.UP && GameController.key == Direction.RIGHT)) {
            turnArray[(int) snek.getHead().getX()][(int) snek.getHead().getY()] = 3;
        } else if ((GameController.lastKey == Direction.RIGHT && GameController.key == Direction.UP) || (GameController.lastKey == Direction.DOWN && GameController.key == Direction.LEFT)) {
            turnArray[(int) snek.getHead().getX()][(int) snek.getHead().getY()] = 1;
        } else if ((GameController.lastKey == Direction.UP && GameController.key == Direction.LEFT) || (GameController.lastKey == Direction.RIGHT && GameController.key == Direction.DOWN)) {
            turnArray[(int) snek.getHead().getX()][(int) snek.getHead().getY()] = 4;
        } else turnArray[(int) snek.getHead().getX()][(int) snek.getHead().getY()] = 0;
    }

    /** Shows the GAME OVER label when the snake dies and hides it after a restart. */
    public void gameOver(Snake snek) {
        if (snek.getDead() && !gameOverVis) {
            gameOverVis = true;
            gameOverLabel.setVisible(true);
        } else if (!snek.getDead() && gameOverVis) {
            gameOverLabel.setVisible(false);
            gameOverVis = false;
        }
    }

    /** Shows the YOU WON label when the game is won and hides it after a restart. */
    public void gameWon() {
        if (game.gameWon() && !gameWonVis) {
            gameWonVis = true;
            gameWonLabel.setVisible(true);
        } else if (!game.gameWon() && gameWonVis) {
            gameWonVis = false;
            gameWonLabel.setVisible(false);
        }
    }

    /** Updates the top-left text: level, score, and any active x2 or combo timer. */
    public void updateScoreLabel() {
        String text = "Level " + game.getLevelNumber() + " " + game.getLevel().getName() + "   Score: " + game.getScorePoints();
        if (game.getDoublePoints().isActive()) {
            text += "   x2 (" + game.getDoublePoints().getMovesLeft() + ")";
        }
        if (game.getCombo().isActive()) {
            text += "   Combo x" + game.getCombo().getMultiplier() + " (" + game.getCombo().getMovesLeft() + ")";
        }
        scoreLabel.setText(text);
    }


    /** Shows the level number and name in the middle until the player starts moving. */
    public void showLevelBanner() {
        levelLabel.setText("LEVEL " + game.getLevelNumber() + "\n" + game.getLevel().getName().toUpperCase());
        levelLabel.setVisible(true);
    }

    public void hideLevelBanner() {
        levelLabel.setVisible(false);
    }

    /** Flashes "COMBO xN!" in the middle for one second. */
    public void showComboPop(int multiplier) {
        comboLabel.setText("COMBO x" + multiplier + "!");
        comboLabel.setVisible(true);
        comboTimer.playFromStart();
    }

}
