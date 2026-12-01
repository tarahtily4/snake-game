package com.tarahtily4.snake.ui.screen;

import javafx.scene.Parent;
import javafx.scene.input.KeyCode;

/** One state of the window: what is shown and how the keys work there. */
public interface Screen {

    /** What the window shows while this screen is current. */
    Parent root();

    void handleKey(KeyCode key);

    /** Called when the screen appears. */
    default void enter() { }

    /** Called when the screen is replaced by another one. */
    default void exit() { }

}