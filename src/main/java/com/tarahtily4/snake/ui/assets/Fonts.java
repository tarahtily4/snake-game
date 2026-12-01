package com.tarahtily4.snake.ui.assets;

import javafx.scene.text.Font;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;

/** Registers the fonts of the game, so that CSS can use them by their family names. */
public final class Fonts {

    private Fonts() {
    }

    public static void load() {
        load("wake-snake.regular.ttf");
        load("belmont.regular.ttf");
    }

    private static void load(String fileName) {

        String path = "/fonts/" + fileName;

        try (InputStream stream = Fonts.class.getResourceAsStream(path)) {

            if (stream == null) {
                throw new IllegalStateException("Font not found: " + path);
            }

            Font font = Font.loadFont(stream, 12);
            if (font == null) {
                throw new IllegalStateException("Cannot read font: " + path);
            }

            // The name to write in CSS.
            System.out.println(fileName + " -> " + font.getFamily());

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

    }

}