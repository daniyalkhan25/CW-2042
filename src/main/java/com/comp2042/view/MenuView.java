package com.comp2042.view;

import java.util.List;

import com.comp2042.model.Level;
import com.comp2042.model.Skin;

import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

/**
 * Builds the decorated parts of the main menu: the meadow background with bushes,
 * the 3D title and a snake that previews the chosen skin.
 */
public class MenuView {

    private static final double WIDTH = 550;
    private static final double HEIGHT = 400;
    private static final double TILE = 25;
    private static final double SEGMENT = 32;
    private static final int BODY_SEGMENTS = 4;

    private final HBox snakePreview = new HBox();

    /** Adds the background, title and snake preview to the menu, behind its buttons. */
    public void decorate(AnchorPane root) {
        Level.Theme meadow = Level.createLevels(20, 20).get(0).getTheme();

        Label title = createTitle();
        AnchorPane.setLeftAnchor(title, 0.0);
        AnchorPane.setRightAnchor(title, 0.0);
        AnchorPane.setTopAnchor(title, 18.0);

        buildSnakePreview();
        snakePreview.setLayoutX((WIDTH - SEGMENT * (BODY_SEGMENTS + 2)) / 2);
        snakePreview.setLayoutY(100);

        root.getChildren().addAll(0, List.of(createBackground(meadow), title, snakePreview));
    }

    /** Recolours the snake preview to show the chosen skin. */
    public void showSkin(Skin skin) {
        snakePreview.setEffect(skin.toEffect());
    }

    /** Draws the Meadow checkerboard with a bush in each corner. */
    private Canvas createBackground(Level.Theme theme) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(theme.background());
        gc.fillRect(0, 0, WIDTH, HEIGHT);
        gc.setFill(theme.backgroundAlt());
        for (int x = 0; x * TILE < WIDTH; x++) {
            for (int y = 0; y * TILE < HEIGHT; y++) {
                if ((x + y) % 2 == 1) {
                    gc.fillRect(x * TILE, y * TILE, TILE, TILE);
                }
            }
        }

        double far = TILE * 2.5;
        double[][] corners = {{TILE / 2, TILE / 2}, {WIDTH - far, TILE / 2}, {TILE / 2, HEIGHT - far}, {WIDTH - far, HEIGHT - far}};
        for (double[] corner : corners) {
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    drawBlock(gc, theme, corner[0] + i * TILE, corner[1] + j * TILE);
                }
            }
        }
        return canvas;
    }

    /** Draws one rounded bush block, the same way the game draws walls. */
    private void drawBlock(GraphicsContext gc, Level.Theme theme, double x, double y) {
        double edge = TILE / 8;
        double gap = TILE / 20;
        double size = TILE - 2 * gap;
        double arc = TILE / 4;
        gc.setFill(theme.wallDark());
        gc.fillRoundRect(x + gap, y + gap, size, size, arc, arc);
        gc.setFill(theme.wall());
        gc.fillRoundRect(x + gap, y + gap, size, size - edge, arc, arc);
        gc.setFill(theme.wallLight());
        gc.fillRoundRect(x + gap + edge, y + gap + edge / 2, size - 2 * edge, edge, edge, edge);
    }

    /** Makes the "SNAKE" title: lime letters with a dark outline and a 3D drop behind them. */
    private Label createTitle() {
        Label title = new Label("SNAKE");
        title.setId("menuTitle");
        title.setAlignment(Pos.CENTER);
        title.setMaxWidth(Double.MAX_VALUE);

        DropShadow outline = new DropShadow(BlurType.ONE_PASS_BOX, Color.web("173404"), 4, 1.0, 0, 0);
        DropShadow depth = new DropShadow(BlurType.ONE_PASS_BOX, Color.web("2a5010"), 0, 0, 5, 5);
        depth.setInput(outline);
        title.setEffect(depth);
        return title;
    }

    /** Lines up the real snake sprites (tail, body, head) facing right. */
    private void buildSnakePreview() {
        snakePreview.getChildren().add(segment("snaketail.png", 90));
        for (int i = 0; i < BODY_SEGMENTS; i++) {
            snakePreview.getChildren().add(segment("snakebody.png", 270));
        }
        snakePreview.getChildren().add(segment("snakehead.png", 90));
    }

    /** Loads one snake sprite, sized and turned to face right. */
    private ImageView segment(String file, double rotation) {
        ImageView view = new ImageView(new Image("resources/views/res/" + file));
        view.setFitWidth(SEGMENT);
        view.setFitHeight(SEGMENT);
        view.setRotate(rotation);
        return view;
    }
}