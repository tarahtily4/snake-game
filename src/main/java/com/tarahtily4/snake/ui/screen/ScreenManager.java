package com.tarahtily4.snake.ui.screen;

import javafx.scene.Scene;

/** Keeps the current screen, switches screens and passes key presses to the current one. */
public final class ScreenManager {

    private final Scene scene;
    private Screen current;

    public ScreenManager(Scene scene) {
        this.scene = scene;
        scene.setOnKeyPressed(event -> {
            if (current != null) {
                current.handleKey(event.getCode());
            }
        });
    }

    public void show(Screen next) {

        if (current != null) {
            current.exit();
        }

        current = next;
        scene.setRoot(next.root());
        next.enter();

    }

}